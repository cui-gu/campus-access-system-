package com.platform.controller.otherAdmin;

import com.platform.Dao.OtherAdminDao;
import com.platform.model.OtherAdmin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "EditOtherAdminServlet", urlPatterns = {"/editOtherAdmin.do"})
public class EditOtherAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OtherAdminDao dao = new OtherAdminDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 直接获取要修改的管理员信息并转发到页面，无需处理角色选项
        String nickname = request.getParameter("nickname");
        try {
            OtherAdmin otherAdmin = dao.findbyNickname(nickname);
            request.setAttribute("otherAdmin", otherAdmin);
        } catch (Exception e) {
            e.printStackTrace();
        }
        request.getRequestDispatcher("/platform/otherAdmin/editOtherAdmin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nickname = request.getParameter("nickname"); // 管理员唯一标识（登录名）
        String name = request.getParameter("name");
        String telephone = request.getParameter("telephone");
        String role = request.getParameter("adminRole"); // 从前端下拉框直接获取角色值（如 audit_admin/school_admin）

        // 构建 OtherAdmin 对象（直接使用前端传递的角色值，需确保前端值与数据库一致）
        OtherAdmin otherAdmin = new OtherAdmin();
        otherAdmin.setNickname(nickname);
        otherAdmin.setName(name);
        otherAdmin.setTelephone(telephone);
        otherAdmin.setRole(role); // 直接设置角色，无需额外映射（前端需传递数据库存储的有效值）

        try {
            boolean success = dao.editOtherAdmin(otherAdmin);
            if (success) {
                // 重定向后立即返回，避免后续代码执行
                response.sendRedirect(request.getContextPath() + "/platform/otherAdmin/searchOtherAdmin.jsp");
                return;
            } else {
                request.setAttribute("error", "修改失败，请检查参数！");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "系统异常：" + e.getMessage());
        }

        // 只有失败时才会执行转发
        request.getRequestDispatcher("/platform/otherAdmin/editOtherAdmin.jsp").forward(request, response);
    }
}