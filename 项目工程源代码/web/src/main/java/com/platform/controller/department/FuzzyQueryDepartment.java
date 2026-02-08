package com.platform.controller.department;

import com.platform.Dao.DepartmentDao;
import com.platform.Dao.DaoException;
import com.platform.model.Department;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "FuzzyQueryDepartment", urlPatterns = {"/fuzzyQueryDepartment.do"})
public class FuzzyQueryDepartment extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        DepartmentDao dao = new DepartmentDao();
        ArrayList<Department> departments = null;
        String message = null; // 将message改为局部变量
        String fuzzydepartmentTable = "";
        String contextPath = request.getContextPath(); // 获取上下文路径

        try {
            departments = dao.findByFuzzyName(name);
            if (departments == null || departments.isEmpty()) {
                message = "<li>未找到任何部门记录!</li>";
            } else {
                // 动态生成部门列表表格
                StringBuilder tableBuilder = new StringBuilder();
                tableBuilder.append("<div class=\"overflow-x-auto\"><table class=\"min-w-full divide-y divide-neutral-200\">");
                tableBuilder.append("<thead>");
                tableBuilder.append("<tr>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">部门号</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">部门类型</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">部门名称</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">操作</th>");
                tableBuilder.append("</tr>");
                tableBuilder.append("</thead>");
                tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");
                for (Department department : departments) {
                    tableBuilder.append("<tr class=\"table-row-animate\">");
                    tableBuilder.append("<td class=\"px-4 py-3\">").append(department.getDept_id()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3\">").append(department.getType()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3\">").append(department.getDept_name()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3\">");

                    // 修改：使用contextPath
                    tableBuilder.append("<a href=\"").append(contextPath).append("/editDepartment.do?dept_id=").append(department.getDept_id()).append("\" class=\"text-primary hover:text-primary/80 transition-colors\">修改</a>");
                    tableBuilder.append("&nbsp;&nbsp;&nbsp;");

                    tableBuilder.append("<a href=\"").append(contextPath).append("/deleteDepartment.do?dept_id=").append(department.getDept_id()).append("\" onclick=\"return confirm('确定要删除该部门吗？')\" class=\"text-danger hover:text-danger/80 transition-colors\">删除</a>");
                    tableBuilder.append("</td>");
                    tableBuilder.append("</tr>");
                }
                tableBuilder.append("</tbody>");
                tableBuilder.append("</table></div>");
                fuzzydepartmentTable = tableBuilder.toString();
            }
        } catch (DaoException e) {
            message = "<li>查询客户信息失败：" + e.getMessage() + "</li>";
            e.printStackTrace();
        }
        request.setAttribute("message", message);
        request.setAttribute("fuzzydepartmentTable", fuzzydepartmentTable);

        // 转发到结果页面
        request.getRequestDispatcher("/platform/department/departmentManage.jsp").forward(request, response);
    }
}