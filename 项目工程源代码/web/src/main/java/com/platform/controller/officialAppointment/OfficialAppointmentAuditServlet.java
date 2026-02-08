package com.platform.controller.officialAppointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.Dao.OfficialAppointmentDao;

@WebServlet("/officialAppointmentAudit.do")
public class OfficialAppointmentAuditServlet extends HttpServlet {
    private OfficialAppointmentDao appointmentDao = new OfficialAppointmentDao();
    private OperationLogDao logDao = new OperationLogDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        String result = "FAIL";
        String errorMessage = null;
        String appointmentId = req.getParameter("appointmentId");
        String auditStatusParam = req.getParameter("auditStatus");
        String currentUser = (String) req.getSession().getAttribute("admin");
        String adminName = (String) req.getSession().getAttribute("adminName");
        String ipAddress = req.getRemoteAddr();
        String userAgent = req.getHeader("User-Agent");

        try {
            // 设置字符编码
            req.setCharacterEncoding("UTF-8");

            // 从Request获取审核参数
            int auditStatus = Integer.parseInt(auditStatusParam);

            // 执行审核操作
            boolean success = appointmentDao.auditAppointment(appointmentId, auditStatus);

            if (success) {
                req.setAttribute("message", "审核成功");
                result = "SUCCESS";
            } else {
                req.setAttribute("message", "审核失败，预约不存在");
                errorMessage = "预约ID不存在: " + appointmentId;
            }

            // 直接转发到管理页面（不再尝试保留查询参数）
            req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            errorMessage = "审核状态参数格式错误: " + auditStatusParam;
            req.setAttribute("error", "参数错误: " + errorMessage);
            req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            errorMessage = "审核异常: " + e.getMessage();
            req.setAttribute("error", "审核异常: " + errorMessage);
            req.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(req, resp);
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            String operationContent = "预约ID: " + appointmentId +
                    ", 审核状态: " + getAuditStatusText(auditStatusParam);

            try {
                logDao.insertLog(
                        currentUser,
                        adminName,
                        "OFFICIAL_APPOINTMENT_AUDIT",
                        operationContent,
                        ipAddress,
                        userAgent,
                        executionTime,
                        result,
                        errorMessage
                );
            } catch (DaoException e) {
                e.printStackTrace();
            }
        }
    }

    private String getAuditStatusText(String statusParam) {
        if (statusParam == null) return "未知";

        try {
            int status = Integer.parseInt(statusParam);
            switch (status) {
                case 0: return "待审核";
                case 1: return "已通过";
                case 2: return "已拒绝";
                default: return "未知状态(" + status + ")";
            }
        } catch (NumberFormatException e) {
            return "无效状态(" + statusParam + ")";
        }
    }
}