package com.platform.controller.deptAdmin;

import com.platform.Dao.DepartmentDao;
import com.platform.Dao.DeptAdminDao;
import com.platform.model.DeptAdmin;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "EditDeptAdminServlet", urlPatterns = {"/editDeptAdmin.do"})
public class EditDeptAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    DeptAdminDao dao = new DeptAdminDao();
    String message = null;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nickname = request.getParameter("nickname");
        DeptAdmin deptAdmin = null;
        try {
            deptAdmin = dao.findbyNickname(nickname);
            DepartmentDao departmentDao = new DepartmentDao();
            ArrayList<String> departmentNames = departmentDao.getAllDepartmentNames();
            request.setAttribute("departmentNames", departmentNames);
        } catch (Exception e) {
            e.printStackTrace();
        }
        request.setAttribute("deptAdmin", deptAdmin);
        RequestDispatcher rd = request.getRequestDispatcher("/platform/DeptAdmin/editDeptAdmin.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String nickname = request.getParameter("nickname");
        String password = "***";
        String deptName = request.getParameter("deptName");
        String telephone = request.getParameter("telephone");
        DeptAdmin deptAdmin = new DeptAdmin(name, nickname, password, deptName, telephone,"false");

        try {
            boolean success = dao.editDeptAdmin(deptAdmin);
            if (success) {
                message = "<li>dept admin edited successfully!</li>";
                response.sendRedirect(request.getContextPath() + "/platform/DeptAdmin/searchDeptAdmin.jsp");            } else {
                message = "<li>dept admin edited failed!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>dept admin edited failed!</li>" + e;
        }
    }
}