package com.platform.controller.department;

import com.platform.Dao.DaoException;
import com.platform.Dao.DepartmentDao;
import com.platform.model.Department;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

// AddDepartmentServlet.java (Servlet层)
@WebServlet(name = "AddDepartmentServlet", urlPatterns = {"/AddDepartmentServlet.do"})
public class AddDepartmentServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        DepartmentDao dao = new DepartmentDao();
        Department department = new Department();
        String message = null;

        try {
            String deptId = request.getParameter("Aid");
            department.setDept_id(deptId);
            department.setType(request.getParameter("type"));
            department.setDept_name(request.getParameter("name"));

            // 预检查部门ID是否已存在
            if (dao.findbyid(deptId)!=null) {
                message = "<li>添加失败：部门号已存在！</li>";
            } else {
                boolean success = dao.addDepartment(department);
                if (success) {
                    message = "<li>department added successfully!</li>";
                } else {
                    message = "<li>department added failed!</li>";
                }
            }
        } catch (DaoException e) {
            // 处理DAO层抛出的异常
            message = "<li>数据库操作异常</li>" + e.getMessage();
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>出现异常</li>" + e.getMessage();
        }

        request.setAttribute("result", message);
        request.setAttribute("department", department);
        RequestDispatcher rd = request.getRequestDispatcher("/platform/department/addDepartmentResult.jsp");
        rd.forward(request, response);
    }
}