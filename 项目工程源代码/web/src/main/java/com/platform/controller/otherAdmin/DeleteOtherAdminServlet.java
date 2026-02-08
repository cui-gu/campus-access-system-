package com.platform.controller.otherAdmin;

import com.platform.Dao.OtherAdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "DeleteOtherAdminServlet", urlPatterns = {"/deleteOtherAdmin.do"})
public class DeleteOtherAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        OtherAdminDao dao = new OtherAdminDao();
        String nickname = request.getParameter("nickname");
        String message = null;

        try {
            boolean success = dao.delOtherAdmin(nickname);
            if (success) {
                message = "<li>管理员删除成功!</li>";
            } else {
                message = "<li>管理员删除失败!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>管理员删除失败!</li>" + e;
        }

        request.setAttribute("result", message);
        request.getRequestDispatcher("/platform/otherAdmin/searchOtherAdmin.jsp").forward(request, response);
    }
}