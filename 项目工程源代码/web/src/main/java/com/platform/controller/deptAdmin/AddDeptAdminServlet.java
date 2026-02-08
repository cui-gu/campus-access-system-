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
import java.util.List;

@WebServlet(name = "AddDeptAdminServlet", urlPatterns = {"/AddDeptAdminServlet.do"})
public class AddDeptAdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DepartmentDao departmentDao = new DepartmentDao();
        try {
            List<String> departmentNames = departmentDao.getAllDepartmentNames();
            request.setAttribute("departmentNames", departmentNames);
        } catch (Exception e) {
            e.printStackTrace();
        }
        RequestDispatcher rd = request.getRequestDispatcher("/platform/DeptAdmin/addDeptAdmin.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        DeptAdminDao dao = new DeptAdminDao();
        DeptAdmin deptAdmin = new DeptAdmin();
        String message = null;
        String targetPage = "/platform/DeptAdmin/addDeptAdminResult.jsp";

        try {
            // 获取表单数据
            deptAdmin.setName(request.getParameter("name"));
            deptAdmin.setNickname(request.getParameter("nickname"));
            String password = request.getParameter("password");
            deptAdmin.setDeptName(request.getParameter("deptName"));
            deptAdmin.setTelephone(request.getParameter("telephone"));

            deptAdmin.setPassword(password);
            // 检查用户名是否已存在
            if (dao.findbyNickname(request.getParameter("nickname"))!=null) {
                message = "<li>添加失败：用户名已存在！</li>";
                throw new IllegalArgumentException("用户名已存在");
            }


            boolean success = dao.addDeptAdmin(deptAdmin);
            if (success) {
                message = "<li>部门管理员添加成功!</li>";
            } else {
                message = "<li>部门管理员添加失败!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>出现异常</li>" + e;
        }

        request.setAttribute("result", message);
        request.setAttribute("deptAdmin", deptAdmin);
        RequestDispatcher rd = request.getRequestDispatcher(targetPage);
        rd.forward(request, response);
    }
}