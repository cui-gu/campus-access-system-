package com.platform.controller.otherAdmin;

import com.platform.Dao.DaoException;
import com.platform.Dao.OtherAdminDao;
import com.platform.model.OtherAdmin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;

@WebServlet(name = "FuzzyQueryOtherAdminServlet", urlPatterns = {"/fuzzyQueryOtherAdmin.do"})
public class FuzzyQueryOtherAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final OtherAdminDao dao = new OtherAdminDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String keyword = request.getParameter("nickname");
        ArrayList<OtherAdmin> otherAdmins = null;
        String message = null;
        StringBuilder tableBuilder = new StringBuilder();
        String contextPath = request.getContextPath();

        try {
            // 调用 OtherAdminDao 的模糊查询方法（查询角色不为 dept_admin 的管理员）
            otherAdmins = dao.findByFuzzyName(keyword);

            if (otherAdmins.isEmpty()) {
                message = "<div class=\"bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4\">未找到匹配的管理员记录！</div>";
            } else {
                // 构建表格头部（新增「管理员角色」列）
                tableBuilder.append("<thead>");
                tableBuilder.append("<tr>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">姓名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">登录名</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">角色</th>"); // 角色列
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">联系电话</th>");
                tableBuilder.append("<th class=\"px-4 py-3 bg-primary text-white text-center text-xs font-medium uppercase tracking-wider\">操作</th>");
                tableBuilder.append("</tr>");
                tableBuilder.append("</thead>");

                // 构建表格数据行
                tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");
                for (OtherAdmin admin : otherAdmins) {
                    String encodedNickname = URLEncoder.encode(admin.getNickname(), "UTF-8");
                    String roleChinese = "audit_admin".equals(admin.getRole()) ? "审计管理员" : "学校管理员"; // 角色中文映射

                    tableBuilder.append("<tr class=\"table-row-animate hover:bg-primary/5\">");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getName()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getNickname()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(roleChinese).append("</td>"); // 显示中文角色
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">").append(admin.getTelephone()).append("</td>");
                    tableBuilder.append("<td class=\"px-4 py-3 text-center\">");

                    // 操作按钮组（垂直排列，适配移动端）
                    tableBuilder.append("<div class=\"flex flex-col gap-1.5 w-full\">");

                    // 修改按钮（指向其他管理员编辑页面）
                    tableBuilder.append("<a href=\"").append(contextPath).append("/editOtherAdmin.do?nickname=").append(encodedNickname)
                            .append("\" class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-blue-50 text-blue-700 rounded-md hover:bg-blue-100 transition-colors\">")
                            .append("<i class=\"fa fa-pen\"></i> 修改</a>");

                    // 删除按钮
                    tableBuilder.append("<a href=\"").append(contextPath).append("/deleteOtherAdmin.do?nickname=").append(encodedNickname)
                            .append("\" onclick=\"return confirm('确定要删除该管理员吗？此操作不可恢复！')\" class=\"flex items-center justify-center gap-1 px-3 py-1.5 bg-red-50 text-red-700 rounded-md hover:bg-red-100 transition-colors\">")
                            .append("<i class=\"fa fa-trash\"></i> 删除</a>");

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
        request.setAttribute("fuzzyOtherAdminTable", tableBuilder.toString()); // 统一命名为 fuzzyOtherAdminTable
        request.getRequestDispatcher("/platform/otherAdmin/searchOtherAdmin.jsp").forward(request, response);
    }
}