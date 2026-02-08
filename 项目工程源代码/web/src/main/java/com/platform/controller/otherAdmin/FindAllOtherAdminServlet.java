package com.platform.controller.otherAdmin;

import com.platform.Dao.OtherAdminDao;
import com.platform.Dao.DaoException;
import com.platform.model.OtherAdmin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;

@WebServlet(name = "FindAllOtherAdminServlet", urlPatterns = {"/FindAllOtherAdminServlet.do"})
public class FindAllOtherAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final OtherAdminDao dao = new OtherAdminDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        ArrayList<OtherAdmin> otherAdmins = null;
        String message = null;
        StringBuilder tableBuilder = new StringBuilder();

        try {
            // 查询所有其他管理员（角色不为 dept_admin）
            otherAdmins = dao.findallOtherAdmin();

            if (otherAdmins == null || otherAdmins.isEmpty()) {
                message = "<div class=\"bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4\">未找到任何其他管理员记录！</div>";
            } else {
                // 构建表格头部（新增「管理员角色」列）
                tableBuilder.append("<thead>");
                tableBuilder.append("<tr>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">姓名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">登录名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">管理员角色</th>"); // 新增角色列
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">联系电话</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">操作</th>");
                tableBuilder.append("</tr>");
                tableBuilder.append("</thead>");

                // 构建表格数据行
                tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");
                for (OtherAdmin admin : otherAdmins) {
                    tableBuilder.append("<tr class=\"table-row-animate hover:bg-primary/5\">");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getName()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getNickname()).append("</td>");

                    // 显示角色中文名称（映射数据库角色值到中文）
                    String roleChinese = "audit_admin".equals(admin.getRole()) ? "审计管理员" : "学校管理员";
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(roleChinese).append("</td>");

                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getTelephone()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center flex flex-col gap-2\">");

                    String nicknameEncoded = URLEncoder.encode(admin.getNickname(), "UTF-8");
                    String contextPath = request.getContextPath();

                    // 修改按钮（指向其他管理员编辑页面）
                    tableBuilder.append("<a href=\"").append(contextPath).append("/editOtherAdmin.do?nickname=").append(nicknameEncoded)
                            .append("\" class=\"text-primary hover:text-primary/80 transition-colors flex items-center justify-center gap-1\">")
                            .append("<i class=\"fa fa-pen\"></i> 修改</a>");

                    // 删除按钮
                    tableBuilder.append("<a href=\"").append(contextPath).append("/deleteOtherAdmin.do?nickname=").append(nicknameEncoded)
                            .append("\" onclick=\"return confirm('确定要删除该管理员吗？')\" class=\"text-danger hover:text-danger/80 transition-colors flex items-center justify-center gap-1\">")
                            .append("<i class=\"fa fa-trash\"></i> 删除</a>");

                    tableBuilder.append("</td>");
                    tableBuilder.append("</tr>");
                }
                tableBuilder.append("</tbody>");
            }
        } catch (DaoException e) {
            message = "<div class=\"bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4\">查询失败：" + e.getMessage() + "</div>";
            e.printStackTrace();
        }

        request.setAttribute("message", message);
        request.setAttribute("otherAdminTable", tableBuilder.toString()); // 更名为 otherAdminTable
        request.getRequestDispatcher("/platform/otherAdmin/searchOtherAdmin.jsp").forward(request, response);
    }
}