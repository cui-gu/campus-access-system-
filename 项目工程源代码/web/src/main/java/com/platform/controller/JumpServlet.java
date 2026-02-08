package com.platform.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet(name = "jump", urlPatterns = {"/jump.do"})
public class JumpServlet extends HttpServlet {
    private static final String ROLE_SCHOOL_ADMIN = "school_admin";
    private static final String ROLE_SYSTEM_ADMIN = "system_admin";
    private static final String ROLE_DEPT_ADMIN = "dept_admin";
    private static final String ROLE_AUDIT_ADMIN = "audit_admin";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String targetPage = request.getParameter("target");
        HttpSession session = request.getSession(false);

        // 未登录时跳转登录页
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/platform/login.jsp");
            return;
        }

        String role = (String) session.getAttribute("adminRole");

        // 权限验证
        if (!hasPermission(role, targetPage, session)) { // 传递session参数
            // 权限不足时跳转首页并提示
            session.setAttribute("errorMsg", "您的权限不足，无法访问该功能！");
            response.sendRedirect(request.getContextPath() + "/platform/error/permissionDenied.jsp");
            return;
        }

        // 合法页面跳转（添加根路径前缀）
        if (isValidTargetPage(targetPage)) {
            // 处理部门管理员参数
            if (ROLE_DEPT_ADMIN.equals(role) && isAppointmentPage(targetPage)) {
                String deptName = (String) session.getAttribute("deptName");
                if (deptName != null) {
                    request.setAttribute("deptName", deptName);
                }
            }
            request.getRequestDispatcher(targetPage).forward(request, response);
        } else {
            session.setAttribute("errorMsg", "无效的操作请求！");
            response.sendRedirect(request.getContextPath() + "/platform/index.jsp");
        }
    }
    // 判断是否为预约相关页面
    private boolean isAppointmentPage(String targetPage) {
        return "platform/socialAppointment/socialAppointmentManage.jsp".equals(targetPage) ||
                "platform/officialAppointment/officialAppointmentManage.jsp".equals(targetPage);
    }

    // 权限验证方法 - 修改：添加session参数
    private boolean hasPermission(String role, String targetPage, HttpSession session) {
        switch (targetPage) {
            case "platform/department/departmentManage.jsp":
                return ROLE_SCHOOL_ADMIN.equals(role);

            case "platform/DeptAdmin/deptAdminIndex.jsp":
                return ROLE_SCHOOL_ADMIN.equals(role);

            case "platform/socialAppointment/socialAppointmentManage.jsp":
                return ROLE_SCHOOL_ADMIN.equals(role) ||
                        (ROLE_DEPT_ADMIN.equals(role) && hasSocialRight(session));

            case "platform/officialAppointment/officialAppointmentManage.jsp":
                return ROLE_SCHOOL_ADMIN.equals(role) || ROLE_DEPT_ADMIN.equals(role);

            case "platform/log/logManagement.jsp":
                return ROLE_AUDIT_ADMIN.equals(role);
            case "platform/otherAdmin/otherAdminIndex.jsp":
                return ROLE_SYSTEM_ADMIN.equals(role);

            default:
                return false;
        }
    }

    // 从Session获取社会预约权限（保持不变）
    private boolean hasSocialRight(HttpSession session) {
        return session != null && session.getAttribute("socialRight") != null &&
                (boolean) session.getAttribute("socialRight");
    }

    // 验证目标页面合法性（保持不变）
    private boolean isValidTargetPage(String target) {
        List<String> allowedPages = Arrays.asList(
                "platform/department/departmentManage.jsp", "platform/DeptAdmin/deptAdminIndex.jsp",
                "platform/socialAppointment/socialAppointmentManage.jsp", "platform/officialAppointment/officialAppointmentManage.jsp",
                "platform/log/logManagement.jsp","platform/otherAdmin/otherAdminIndex.jsp"
        );
        return allowedPages.contains(target);
    }
}