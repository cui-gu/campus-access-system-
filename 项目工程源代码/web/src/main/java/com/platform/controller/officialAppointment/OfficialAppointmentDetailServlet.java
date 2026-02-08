package com.platform.controller.officialAppointment;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.StringJoiner;

import com.platform.Dao.CompanionDao;
import com.platform.model.Companion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.platform.Dao.OfficialAppointmentDao;
import com.platform.model.OfficialAppointment;

@WebServlet("/officialAppointmentDetail.do")
public class OfficialAppointmentDetailServlet extends HttpServlet {
    private OfficialAppointmentDao appointmentDao = new OfficialAppointmentDao();
    private CompanionDao companionDao = new CompanionDao(); // 初始化随行人员DAO

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String appointmentId = req.getParameter("appointmentId");
        if (appointmentId == null || appointmentId.isEmpty()) {
            req.setAttribute("message", "缺少预约ID");
            req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
            return;
        }

        try {
            // 查询公务预约详情
            OfficialAppointment appointment = appointmentDao.getAppointmentById(appointmentId);

            if (appointment != null) {
                // 查询随行人员信息
                List<Companion> companions = companionDao.getCompanionsByOfficialAppointmentId(appointmentId);

                // 构建随行人员表格
                StringJoiner companionsTable = new StringJoiner("");
                if (companions != null && !companions.isEmpty()) {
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

                // 设置审核状态文本
                String statusText = "";
                switch (appointment.getAuditStatus()) {
                    case 0: statusText = "待审核"; break;
                    case 1: statusText = "已通过"; break;
                    case 2: statusText = "已拒绝"; break;
                    default: statusText = "未知状态";
                }

                // 设置状态样式类
                String statusClass = getStatusClass(appointment.getAuditStatus());

                // 将数据存入request
                req.setAttribute("appointment", appointment);
                req.setAttribute("appointmentDateStr", appointmentDateStr);
                req.setAttribute("applyDateStr", applyDateStr);
                req.setAttribute("statusText", statusText);
                req.setAttribute("statusClass", statusClass);
                req.setAttribute("companionsInfo", companionsTable.toString()); // 传递随行人员表格

                req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentDetail.jsp").forward(req, resp);
            } else {
                req.setAttribute("message", "预约不存在");
                req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "获取详情失败: " + e.getMessage());
            req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
        }
    }

    private String getStatusClass(int status) {
        switch (status) {
            case 0: return "pending";
            case 1: return "approved";
            case 2: return "rejected";
            default: return "";
        }
    }
}