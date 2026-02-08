package com.platform.controller.deptAdmin;

import com.platform.Dao.DeptAdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "EditOfficalRightServlet", urlPatterns = {"/editOffcialRight.do"})
public class EditOfficalRightServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        DeptAdminDao dao = new DeptAdminDao();
        String nickname = request.getParameter("nickname");
        boolean right = Boolean.parseBoolean(request.getParameter("right"));
        String message = null;
        try {
            boolean success = dao.editDeptAdminOfficialRight(nickname,right);
            if (success) {
                message = "<li>dept admin authorized successfully!</li>";
            } else {
                message = "<li>dept admin authorized failed!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>dept admin deleted failed!</li>" + e;
        }
        request.setAttribute("result", message);
        request.getRequestDispatcher("/platform/DeptAdmin/searchDeptAdmin.jsp").forward(request, response);
    }
}