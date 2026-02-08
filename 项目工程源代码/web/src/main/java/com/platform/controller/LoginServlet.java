package com.platform.controller;

import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

@WebServlet(name = "loginServlet", urlPatterns = {"/login.do", "/logout.do"})
public class LoginServlet extends HttpServlet {
    private DataSource dataSource;
    private OperationLogDao logDao = new OperationLogDao();
    // 登录失败最大次数
    private static final int MAX_LOGIN_ATTEMPTS = 5;
    // 锁定时间（30 分钟）
    private static final long LOCK_TIME_DURATION = 30 * 60 * 1000;

    @Override
    public void init() throws ServletException {
        try {
            Context context = new InitialContext();
            dataSource = (DataSource) context.lookup("java:comp/env/jdbc/webstoreDS");
        } catch (NamingException e) {
            throw new ServletException("初始化数据源失败", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String ipAddress = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");
        String adminName = "无管理员";
        String result = "FAIL";
        String errorMessage = null;
        boolean loginSuccess = false; // 新增标志变量

        HttpSession session = request.getSession();
        // 获取存储所有用户名失败次数的Map
        Map<String, Integer> usernameAttempts = (Map<String, Integer>) session.getAttribute("usernameAttempts");
        if (usernameAttempts == null) {
            usernameAttempts = new HashMap<>();
            session.setAttribute("usernameAttempts", usernameAttempts);
        }

        // 获取存储所有用户名锁定时间的Map
        Map<String, Long> usernameLockTimes = (Map<String, Long>) session.getAttribute("usernameLockTimes");
        if (usernameLockTimes == null) {
            usernameLockTimes = new HashMap<>();
            session.setAttribute("usernameLockTimes", usernameLockTimes);
        }

        // 获取当前用户名的失败次数
        Integer loginAttempts = usernameAttempts.getOrDefault(username, 0);

        // 检查当前用户名是否被锁定
        Long lockTime = usernameLockTimes.get(username);
        if (loginAttempts >= MAX_LOGIN_ATTEMPTS && lockTime != null
                && System.currentTimeMillis() - lockTime < LOCK_TIME_DURATION) {
            errorMessage = "您已被锁定，请在 30 分钟后重试。";
        } else {
            try (Connection conn = dataSource.getConnection()) {
                String sql = "SELECT name, nickname, password, role, deptName, socialRight, officalRight " +
                        "FROM admins " +
                        "WHERE nickname = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next()) {
                            adminName = rs.getString("name");
                            String dbPassword = rs.getString("password");
                            String role = rs.getString("role");
                            String deptName = rs.getString("deptName");
                            boolean socialRight = rs.getBoolean("socialRight");
                            boolean officalRight = rs.getBoolean("officalRight");

                            if (sm3(password).equals(dbPassword)) {
                                // 登录成功，重置特定用户名的失败次数和锁定时间
                                usernameAttempts.remove(username);
                                usernameLockTimes.remove(username);
                                session.setAttribute("usernameAttempts", usernameAttempts);
                                session.setAttribute("usernameLockTimes", usernameLockTimes);

                                session.setAttribute("admin", username);
                                session.setAttribute("adminName", adminName);
                                session.setAttribute("adminRole", role);
                                if ("dept_admin".equals(role)) {
                                    session.setAttribute("deptName", deptName);
                                    session.setAttribute("socialRight", socialRight);
                                    session.setAttribute("officalRight", officalRight);
                                }
                                // 设置会话超时时间为 30 分钟
                                session.setMaxInactiveInterval(30 * 60);
                                result = "SUCCESS";
                                loginSuccess = true; // 标记登录成功
                            } else {
                                // 密码错误，增加特定用户名的失败次数
                                loginAttempts++;
                                usernameAttempts.put(username, loginAttempts);
                                session.setAttribute("usernameAttempts", usernameAttempts);

                                if (loginAttempts >= MAX_LOGIN_ATTEMPTS) {
                                    usernameLockTimes.put(username, System.currentTimeMillis());
                                    session.setAttribute("usernameLockTimes", usernameLockTimes);
                                    errorMessage = "您已被锁定，请在 30 分钟后重试。";
                                } else {
                                    errorMessage = "密码错误！您还有 " + (MAX_LOGIN_ATTEMPTS - loginAttempts) + " 次尝试机会。";
                                }
                            }
                        } else {
                            // 用户不存在，增加特定用户名的失败次数
                            loginAttempts++;
                            usernameAttempts.put(username, loginAttempts);
                            session.setAttribute("usernameAttempts", usernameAttempts);

                            if (loginAttempts >= MAX_LOGIN_ATTEMPTS) {
                                usernameLockTimes.put(username, System.currentTimeMillis());
                                session.setAttribute("usernameLockTimes", usernameLockTimes);
                                errorMessage = "您已被锁定，请在 30 分钟后重试。";
                            } else {
                                errorMessage = "管理员账号不存在！您还有 " + (MAX_LOGIN_ATTEMPTS - loginAttempts) + " 次尝试机会。";
                            }
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                errorMessage = "数据库连接失败，请联系管理员";
            } catch (Exception e) {
                e.printStackTrace();
                errorMessage = "登录失败：" + e.getMessage();
            }
        }

        // 无论登录成功或失败，都记录日志
        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(username, adminName, "LOGIN", "用户尝试登录", ipAddress, userAgent, executionTime, result, errorMessage);
        } catch (DaoException e) {
            e.printStackTrace();
            // 考虑添加更详细的错误处理
        }

        // 根据登录结果处理响应
        if (loginSuccess) {
            response.sendRedirect(request.getContextPath() + "/platform/index.jsp");
        } else {
            request.setAttribute("error", errorMessage);
            request.getRequestDispatcher("/platform/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String servletPath = request.getServletPath(); // 获取当前请求的 Servlet 路径
        if ("/logout.do".equals(servletPath)) { // 直接匹配退出路径
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate(); // 销毁会话
            }
            response.sendRedirect(request.getContextPath() + "/platform/login.jsp"); // 重定向到登录页
            return;
        }
        // 其他GET请求重定向到登录页
        response.sendRedirect(request.getContextPath() + "/platform/login.jsp");
    }

    // SM3加密方法（保持不变）
    private String sm3(String input) {
        try {
            Security.addProvider(new BouncyCastleProvider());
            MessageDigest digest = MessageDigest.getInstance("SM3", "BC");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException | NoSuchProviderException e) {
            throw new RuntimeException("SM3加密失败: " + e.getMessage(), e);
        }
    }
}