package com.platform.controller.blacklist;

import com.platform.Dao.BlacklistDao;
import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.model.Blacklist;
import com.platform.model.BlacklistViewModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/blacklistAdd.do")
public class BlacklistAddServlet extends HttpServlet {
    private BlacklistDao blacklistDao = new BlacklistDao();
    private OperationLogDao logDao = new OperationLogDao(); // 添加日志DAO实例


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long startTime = System.currentTimeMillis(); // 记录开始时间
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取当前用户信息
        String currentUser = (String) request.getSession().getAttribute("admin");
        String adminName = (String) request.getSession().getAttribute("adminName");

        String ipAddress = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");
        String result = "FAIL";
        String errorMessage = null;

        BlacklistViewModel viewModel = new BlacklistViewModel();

        // 获取表单参数
        String userId = request.getParameter("userId");
        String userName = request.getParameter("userName");
        String reason = request.getParameter("reason");

        // 参数验证
        if (userId == null || userId.isEmpty() || userName == null || userName.isEmpty()) {
            viewModel.setErrorMessage("用户ID和用户名不能为空");
            // 保留已输入的参数
            viewModel.setUserId(userId);
            viewModel.setUserName(userName);
            viewModel.setReasonKeyword(reason);
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/blacklist/blacklistAdd.jsp").forward(request, response);
            return;
        }

        // 创建黑名单对象
        Blacklist blacklist = new Blacklist();
        blacklist.setUserId(userId);
        blacklist.setUserName(userName);
        blacklist.setReason(reason);

        // 调用DAO添加黑名单
        try {
            if (blacklistDao.addToBlacklist(blacklist)) {
                // 成功后转发到结果页面
                request.setAttribute("userId", userId);
                request.setAttribute("userName", userName);
                request.getRequestDispatcher("/platform/blacklist/blacklistAddSuccess.jsp").forward(request, response);
                return;
            } else {
                viewModel.setErrorMessage("添加黑名单失败，请重试");
            }
        } catch (DaoException e) {
            e.printStackTrace();
            viewModel.setErrorMessage("添加黑名单异常: " + e.getMessage());
        }

        // 保留表单参数
        viewModel.setUserId(userId);
        viewModel.setUserName(userName);
        viewModel.setReasonKeyword(reason);



        // 转发到添加页面（修正路径）
        request.setAttribute("viewModel", viewModel);
        request.getRequestDispatcher("/platform/blacklist/blacklistAdd.jsp").forward(request, response);
        // 记录成功日志
        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(currentUser, adminName, "SEARCH_BLACKLIST",
                    buildOperationContent(request), ipAddress, userAgent,
                    executionTime, result, null);
        } catch (DaoException e) {
            e.printStackTrace(); // 日志记录失败，打印异常
        }

    }
    // 构建操作内容
    private String buildOperationContent(HttpServletRequest request) {
        StringBuilder content = new StringBuilder("添加内容: ");
        content.append("用户ID=").append(request.getParameter("userId") != null ? request.getParameter("userId") : "");
        content.append(", 用户名=").append(request.getParameter("userName") != null ? request.getParameter("userName") : "");
        content.append(", 原因关键词=").append(request.getParameter("reason") != null ? request.getParameter("reasonKeyword") : "");
        String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        content.append(", 开始日期=").append(currentDate); // 设置为当前日期
        return content.toString();
    }
}