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
import java.util.List;

@WebServlet(name = "findDepartment", urlPatterns = {"/FindDepartmentServlet.do"})
public class findDepartment extends HttpServlet {
    DepartmentDao dao = new DepartmentDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 处理"查询所有客户"请求
        request.setCharacterEncoding("UTF-8");
        List<Department> departments = null;
        String message = null; // 将message改为局部变量
        String departmentTable = "";
        String contextPath = request.getContextPath(); // 获取上下文路径

        try {
            departments = dao.findallDepartment();
            if (departments == null || departments.isEmpty()) {
                message = "<li>未找到任何部门记录!</li>";
            } else {
                // 动态生成客户列表表格
                StringBuilder tableBuilder = new StringBuilder();
                tableBuilder.append("<div class=\"overflow-x-auto\"><table class=\"min-w-full divide-y divide-neutral-200\">");
                tableBuilder.append("<thead>");
                tableBuilder.append("<tr>");
                // 明确表头单元格宽度和文本对齐方式
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-center text-xs font-medium text-neutral-500 uppercase tracking-wider\" style=\"width: 20%;\">部门号</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-center text-xs font-medium text-neutral-500 uppercase tracking-wider\" style=\"width: 20%;\">部门类型</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-center text-xs font-medium text-neutral-500 uppercase tracking-wider\" style=\"width: 30%;\">部门名称</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-neutral-50 text-center text-xs font-medium text-neutral-500 uppercase tracking-wider\" style=\"width: 30%;\">操作</th>");
                tableBuilder.append("</tr>");
                tableBuilder.append("</thead>");
                tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");
                for (Department department : departments) {
                    tableBuilder.append("<tr class=\"table-row-animate\">");
                    // 明确数据单元格宽度和文本对齐方式
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\" style=\"width: 10%;\">").append(department.getDept_id()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\" style=\"width: 20%;\">").append(department.getType()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\" style=\"width: 30%;\">").append(department.getDept_name()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\" style=\"width: 40%;\">");

                    // 修改：使用contextPath
                    tableBuilder.append("<a href=\"").append(contextPath).append("/editDepartment.do?dept_id=").append(department.getDept_id()).append("\" class=\"text-primary hover:text-primary/80 transition-colors\">修改</a>");
                    tableBuilder.append("&nbsp;&nbsp;&nbsp;");

                    tableBuilder.append("<a href=\"").append(contextPath).append("/deleteDepartment.do?dept_id=").append(department.getDept_id()).append("\" onclick=\"return confirm('确定要删除该部门吗？')\" class=\"text-danger hover:text-danger/80 transition-colors\">删除</a>");
                    tableBuilder.append("</td>");
                    tableBuilder.append("</tr>");
                }
                tableBuilder.append("</tbody>");
                tableBuilder.append("</table></div>");
                departmentTable = tableBuilder.toString();
            }
        } catch (DaoException e) {
            message = "<li>查询客户信息失败：" + e.getMessage() + "</li>";
            e.printStackTrace();
        }

        // 将结果存入request属性
        request.setAttribute("message", message);
        request.setAttribute("departmentTable", departmentTable);

        // 转发到结果页面
        request.getRequestDispatcher("/platform/department/departmentManage.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("Fid");
        Department department;
        String message = null; // 将message改为局部变量
        String contextPath = request.getContextPath(); // 获取上下文路径

        try {
            // 查询单个客户
            department = dao.findbyid(id);

            if (department == null) {
                message = "未找到部门ID为 " + id + " 的记录";
            } else {
                // 构建修改和删除链接
                String editLink = contextPath + "/editDepartment.do?dept_id=" + department.getDept_id();
                String deleteLink = contextPath + "/deleteDepartment.do?dept_id=" + department.getDept_id();

                // 设置链接属性
                request.setAttribute("editLink", editLink);
                request.setAttribute("deleteLink", deleteLink);
                request.setAttribute("department", department);
            }
        } catch (DaoException e) {
            message = "数据库错误: " + e.getMessage();
            e.printStackTrace();
        }

        // 将结果和消息存入request属性
        request.setAttribute("message", message);

        // 统一使用forward转发请求
        request.getRequestDispatcher("/platform/department/departmentManage.jsp").forward(request, response);
    }
}