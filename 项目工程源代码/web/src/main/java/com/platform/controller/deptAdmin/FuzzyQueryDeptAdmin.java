package com.platform.controller.deptAdmin;

import com.platform.Dao.DeptAdminDao;
import com.platform.Dao.DaoException;
import com.platform.model.DeptAdmin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;


@WebServlet(name = "FuzzyQueryDeptAdmin", urlPatterns = {"/fuzzyQueryDeptAdmin.do"})
public class FuzzyQueryDeptAdmin extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final DeptAdminDao dao = new DeptAdminDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String keyword = request.getParameter("nickname");
        ArrayList<DeptAdmin> deptAdmins = null;
        String message = null;
        StringBuilder tableBuilder = new StringBuilder();
        String contextPath = request.getContextPath();

        try {
            deptAdmins = dao.findByFuzzyName(keyword);
            if (deptAdmins.isEmpty()) {
                message = "<div class=\"bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4\">未找到匹配的管理员记录！</div>";
            } else {
                // 构建表格头部
                tableBuilder.append("<thead>");
                tableBuilder.append("<tr>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">姓名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">登录名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">所在部门</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">联系电话</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">社会权限</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">公务权限</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">操作</th>");
                tableBuilder.append("</tr>");
                tableBuilder.append("</thead>");

                // 构建表格内容
                tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");
                for (DeptAdmin admin : deptAdmins) {
                    String encodedNickname = URLEncoder.encode(admin.getNickname(), "UTF-8");

                    tableBuilder.append("<tr class=\"table-row-animate hover:bg-primary/5\">");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getName()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getNickname()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getDeptName()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getTelephone()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.isSocialRight() ? "已授权" : "未授权").append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.isOfficalRight() ? "已授权" : "未授权").append("</td>");

                    // 操作列 - 使用垂直排列的按钮组
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">");
                    tableBuilder.append("<div class=\"flex flex-col gap-1.5 w-full\">");

                    // 修改按钮
                    tableBuilder.append("<a href=\"").append(contextPath).append("/editDeptAdmin.do?nickname=").append(encodedNickname)
                            .append("\" class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-blue-50 text-blue-700 rounded-md hover:bg-blue-100 transition-colors\">")
                            .append("<i class=\"fa fa-pen\"></i> 修改</a>");
                    // 删除按钮
                    tableBuilder.append("<a href=\"").append(contextPath).append("/deleteDeptAdmin.do?nickname=").append(encodedNickname)
                            .append("\" onclick=\"return confirm('确定要删除该管理员吗？此操作不可恢复！')\" ")
                            .append("class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-red-50 text-red-700 rounded-md hover:bg-red-100 transition-colors\">")
                            .append("<i class=\"fa fa-trash\"></i> 删除</a>");

                    // 社会授权按钮（根据当前状态动态显示）
                    if (admin.isSocialRight()) {
                        tableBuilder.append("<a href=\"").append(contextPath).append("/editSocialRight.do?nickname=").append(encodedNickname)
                                .append("&right=false\" onclick=\"return confirm('确定要取消社会授权吗？')\" ")
                                .append("class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-red-50 text-red-700 rounded-md hover:bg-red-100 transition-colors\">")
                                .append("<i class=\"fa fa-times-circle\"></i> 取消社会授权</a>");
                    } else {
                        tableBuilder.append("<a href=\"").append(contextPath).append("/editSocialRight.do?nickname=").append(encodedNickname)
                                .append("&right=true\" onclick=\"return confirm('确定要社会授权吗？')\" ")
                                .append("class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-green-50 text-green-700 rounded-md hover:bg-green-100 transition-colors\">")
                                .append("<i class=\"fa fa-check-circle\"></i> 社会授权</a>");
                    }

                    // 公务授权按钮（根据当前状态动态显示）
                    if (admin.isOfficalRight()) {
                        tableBuilder.append("<a href=\"").append(contextPath).append("/editOffcialRight.do?nickname=").append(encodedNickname)
                                .append("&right=false\" onclick=\"return confirm('确定要取消公务授权吗？')\" ")
                                .append("class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-red-50 text-red-700 rounded-md hover:bg-red-100 transition-colors\">")
                                .append("<i class=\"fa fa-times-circle\"></i> 取消公务授权</a>");
                    } else {
                        tableBuilder.append("<a href=\"").append(contextPath).append("/editOffcialRight.do?nickname=").append(encodedNickname)
                                .append("&right=true\" onclick=\"return confirm('确定要公务授权吗？')\" ")
                                .append("class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-green-50 text-green-700 rounded-md hover:bg-green-100 transition-colors\">")
                                .append("<i class=\"fa fa-check-circle\"></i> 公务授权</a>");
                    }

                    tableBuilder.append("</div></td>");
                    tableBuilder.append("</tr>");
                }
                tableBuilder.append("</tbody>");
            }
        } catch (DaoException e) {
            message = "<div class=\"bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4\">查询出错：" + e.getMessage() + "</div>";
            e.printStackTrace();
        }

        request.setAttribute("message", message);
        request.setAttribute("fuzzyDeptAdminTable", tableBuilder.toString());
        request.getRequestDispatcher("/platform/DeptAdmin/searchDeptAdmin.jsp").forward(request, response);
    }
}