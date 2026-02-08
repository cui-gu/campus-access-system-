package com.platform.controller.department;

import com.platform.Dao.DepartmentDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "DeleteDepartmentServlet", urlPatterns = {"/deleteDepartment.do"})
public class DeleteDepartmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DepartmentDao dao = new DepartmentDao();
        String dept_id = request.getParameter("dept_id");
        String message = null;
        try {
            boolean success = dao.delDepartment(dept_id);
            if (success) {
                message = "<li>department deleted successfully!</li>";
            } else {
                message = "<li>department deleted failed!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>department deleted failed!</li>" + e;
        }
        request.setAttribute("result", message);
        RequestDispatcher rd = getServletContext().getRequestDispatcher("/platform/department/departmentManage.jsp");
        rd.forward(request, response);
    }
}