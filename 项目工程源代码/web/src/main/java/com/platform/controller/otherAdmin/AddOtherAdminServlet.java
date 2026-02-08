package com.platform.controller.otherAdmin;

import com.platform.Dao.OtherAdminDao;
import com.platform.model.OtherAdmin;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "AddOtherAdminServlet", urlPatterns = {"/AddOtherAdminServlet.do"})
public class AddOtherAdminServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        OtherAdminDao dao = new OtherAdminDao();
        OtherAdmin otherAdmin = new OtherAdmin();
        String message = null;
        String targetPage = "/platform/otherAdmin/addOtherAdminResult.jsp";

        try {
            // 获取表单数据
            otherAdmin.setName(request.getParameter("name"));
            otherAdmin.setNickname(request.getParameter("nickname"));
            String password = request.getParameter("password");
            otherAdmin.setTelephone(request.getParameter("telephone"));

            // 处理角色选择（直接使用前端传递的值）
            String role = request.getParameter("adminRole");
            // 确保角色值有效
            if (!"audit_admin".equals(role) && !"school_admin".equals(role)) {
                throw new IllegalArgumentException("无效的角色选择");
            }
            otherAdmin.setRole(role);

            // 密码加密（在DAO层处理）
            otherAdmin.setPassword(password);
            // 检查用户名是否已存在
            if (dao.findbyNickname(request.getParameter("nickname"))!=null) {
                message = "<li>添加失败：用户名已存在！</li>";
                throw new IllegalArgumentException("用户名已存在");
            }


            boolean success = dao.addOtherAdmin(otherAdmin);
            if (success) {
                message = "<li>管理员添加成功!</li>";
            } else {
                message = "<li>管理员添加失败!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>出现异常</li>" + e;
        }

        request.setAttribute("result", message);
        request.setAttribute("otherAdmin", otherAdmin);
        RequestDispatcher rd = request.getRequestDispatcher(targetPage);
        rd.forward(request, response);
    }
}