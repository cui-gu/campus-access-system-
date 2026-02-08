package com.platform.controller.socialAppointment;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.StringJoiner;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.platform.Dao.SocialAppointmentDao;
import com.platform.Dao.CompanionDao;
import com.platform.model.SocialAppointment;
import com.platform.model.Companion;

@WebServlet("/socialAppointmentDetail.do")
public class SocialAppointmentDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String appointmentId = request.getParameter("appointmentId");
        if (appointmentId == null || appointmentId.isEmpty()) {
            request.setAttribute("message", "缺少预约 ID");
            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
            return;
        }

        SocialAppointmentDao appointmentDao = new SocialAppointmentDao();
        CompanionDao companionDao = new CompanionDao();

        try {
            // 获取预约信息
            SocialAppointment appointment = appointmentDao.getAppointmentById(appointmentId);
            if (appointment == null) {
                request.setAttribute("message", "预约记录不存在");
                request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
                return;
            }

            // 获取随行人员信息
            List<Companion> companions = companionDao.getCompanionsBySocialAppointmentId(appointmentId);

            // 构建随行人员信息的 HTML 表格内容
            StringJoiner companionsTable = new StringJoiner("");
            if (companions != null &&!companions.isEmpty()) {
                companionsTable.add("<table class=\"companions-table\"><thead><tr><th>序号</th><th>姓名</th><th>身份证号</th><th>联系电话</th></tr></thead><tbody>");
                for (int i = 0; i < companions.size(); i++) {
                    Companion companion = companions.get(i);
                    companionsTable.add("<tr><td>" + (i + 1) + "</td><td>" + companion.getName() + "</td><td>" + companion.getIdCard() + "</td><td>" + companion.getPhone() + "</td></tr>");
                }
                companionsTable.add("</tbody></table>");
            } else {
                companionsTable.add("<div class=\"no-data\">暂无随行人员信息</div>");
            }

            // 格式化日期
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String appointmentDateStr = appointment.getAppointmentDate() != null
                    ? dateFormat.format(appointment.getAppointmentDate()) : "";
            String applyDateStr = appointment.getApplyDate() != null
                    ? dateFormat.format(appointment.getApplyDate()) : "";

            // 设置状态文本
            String statusText = "";
            switch (appointment.getAuditStatus()) {
                case 0:
                    statusText = "待审核";
                    break;
                case 1:
                    statusText = "已通过";
                    break;
                case 2:
                    statusText = "已拒绝";
                    break;
                default:
                    statusText = "未知状态";
            }


            // 将格式化后的数据存入 request
            request.setAttribute("appointment", appointment);
            request.setAttribute("appointmentDateStr", appointmentDateStr);
            request.setAttribute("applyDateStr", applyDateStr);
            request.setAttribute("statusText", statusText);
            request.setAttribute("statusClass", getStatusClass(appointment.getAuditStatus()));
            request.setAttribute("companionsInfo", companionsTable.toString());

            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentDetail.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "查询预约详情失败: " + e.getMessage());
            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
        }
    }

    private String getStatusClass(int status) {
        switch (status) {
            case 0:
                return "pending";
            case 1:
                return "approved";
            case 2:
                return "rejected";
            default:
                return "";
        }
    }
}