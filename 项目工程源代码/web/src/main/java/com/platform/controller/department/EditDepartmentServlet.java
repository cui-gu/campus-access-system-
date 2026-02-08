package com.platform.controller.department;
import com.platform.Dao.DepartmentDao;
import com.platform.model.Department;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet(name = "EditDepartmentServlet", urlPatterns = {"/editDepartment.do"})
public class EditDepartmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    DepartmentDao dao = new DepartmentDao();
    String message = null;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String dept_id = request.getParameter("dept_id");
        DepartmentDao dao = new DepartmentDao();
        Department department = null;
        try {
            department = dao.findbyid(dept_id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        request.setAttribute("department", department);
        RequestDispatcher rd = request.getRequestDispatcher("/platform/department/editDepartment.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String dept_id = request.getParameter("dept_id");
        String type = request.getParameter("type");
        String dept_name = request.getParameter("dept_name");
        Department department = new Department(dept_id, type, dept_name);

        try {
            boolean success = dao.editDepartment(department);
            if (success) {
                message = "部门修改成功！";
            } else {
                message = "部门修改失败！";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "部门修改失败：" + e.getMessage();
        }
        request.setAttribute("message", message); // 传递消息到目标页面

        // 重定向到 departmentManage.jsp（推荐，避免 POST 重复提交）
        response.sendRedirect(request.getContextPath() + "/platform/department/departmentManage.jsp");

        // 或使用 forward（需确保路径正确且为 POST 请求）：
        // RequestDispatcher rd = request.getRequestDispatcher("/platform/department/departmentManage.jsp");
        // rd.forward(request, response);
    }
    }
