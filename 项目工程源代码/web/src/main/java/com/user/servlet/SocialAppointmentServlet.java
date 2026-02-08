package com.user.servlet;

import com.platform.Dao.BlacklistDao;
import com.user.Dao.BaseDao;
import com.user.Dao.CompanionDao;
import com.user.Util.SM4Util;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.user.Dao.AppointmentDao;
import com.user.Dao.UserDao;
import com.user.model.SocialAppointment;
import com.user.model.SocialCompanion;
import com.user.model.SocialUser;

@WebServlet(name = "SocialAppointmentServlet", urlPatterns = {"/socialAppointment.do"})
public class SocialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm");
    private static final Logger logger = Logger.getLogger(SocialAppointmentServlet.class.getName());
    private static final BaseDao baseDao = new BaseDao();
    private BlacklistDao blacklistDao = new BlacklistDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            String campus = request.getParameter("campus");
            String appointmentDateStr = request.getParameter("appointmentDate");
            String entryTimeStr = request.getParameter("entryTime");
            String exitTimeStr = request.getParameter("exitTime");
            String unit = request.getParameter("unit");
            String applicantName = request.getParameter("applicantName");
            String idCard = request.getParameter("idCard");
            String phone = request.getParameter("phone");
            String transport = request.getParameter("transport");
            String vehicleInfo = request.getParameter("vehicleInfo");

            if (campus == null || campus.trim().isEmpty() ||
                    appointmentDateStr == null || appointmentDateStr.trim().isEmpty() ||
                    entryTimeStr == null || entryTimeStr.trim().isEmpty() ||
                    applicantName == null || applicantName.trim().isEmpty() ||
                    idCard == null || idCard.trim().isEmpty() ||
                    phone == null || phone.trim().isEmpty() ||
                    unit == null || unit.trim().isEmpty()) {

                request.setAttribute("error", "请填写所有必填字段");
                request.getRequestDispatcher("user/appointment_failed.jsp").forward(request, response);
                return;
            }
            if (idCard != null && !idCard.isEmpty()) {
                try {
                    // 查询黑名单
                    String encryptedIdCard = SM4Util.encrypt(idCard);
                    boolean isInBlacklist = blacklistDao.isUserInBlacklist(encryptedIdCard);

                    if (isInBlacklist) {
                        // 用户在黑名单中，重定向到首页
                        request.getSession().setAttribute("errorMessage", "您已被列入黑名单，无法预约");
                        response.sendRedirect(request.getContextPath() + "/user/appointment_failed.jsp");
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    // 发生异常时继续请求
                }
            }

            int visitorCount = 1;
            String visitorCountStr = request.getParameter("visitorCount");
            if (visitorCountStr != null && !visitorCountStr.trim().isEmpty()) {
                try {
                    visitorCount = Integer.parseInt(visitorCountStr);
                    if (visitorCount < 1) {
                        visitorCount = 1;
                        logger.warning("访客数量小于1，已自动设置为1");
                    }
                } catch (NumberFormatException e) {
                    logger.warning("访客数量格式错误，使用默认值1");
                }
            }
            logger.info("最终访客数量: " + visitorCount);

            Date appointmentDate = null;
            Date entryTime = null;
            try {
                if (appointmentDateStr != null) {
                    appointmentDate = DATE_FORMAT.parse(appointmentDateStr);
                }
                if (entryTimeStr != null) {
                    entryTime = TIME_FORMAT.parse(entryTimeStr);
                }
            } catch (ParseException e) {
                logger.log(Level.WARNING, "日期格式错误", e);
                request.setAttribute("error", "日期或时间格式错误，请使用正确格式");
                request.getRequestDispatcher("user/appointment_failed.jsp").forward(request, response);
                return;
            }

            if (appointmentDate != null && appointmentDate.before(new Date())) {
                request.setAttribute("error", "预约日期必须为今天或未来");
                request.getRequestDispatcher("user/appointment_failed.jsp").forward(request, response);
                return;
            }

            String appointmentId = generateAppointmentId();

            SocialAppointment appointment = new SocialAppointment();
            appointment.setAppointmentId(appointmentId);
            appointment.setCampus(campus);
            appointment.setAppointmentDate(appointmentDate);
            appointment.setEntryTime(entryTimeStr);
            appointment.setExitTime(exitTimeStr);
            appointment.setUnit(unit);
            appointment.setApplicantName(applicantName);
            appointment.setIdCard(idCard);
            appointment.setPhone(phone);
            appointment.setTransport(transport);
            appointment.setVehicleInfo(vehicleInfo);
            appointment.setVisitorCount(visitorCount);
            appointment.setAuditStatus(1);
            appointment.setApplyDate(new Date());

            SocialUser user = new SocialUser();
            user.setName(applicantName);
            user.setAppointmentDate(appointmentDate);
            user.setIdCard(idCard);
            user.setPhone(phone);
            user.setVisitorCount(visitorCount);
            user.setAuditStatus("pending");

            List<SocialCompanion> companions = new ArrayList<>();
            String companionCountStr = request.getParameter("companionCount");
            int companionCount = 0;

            if (companionCountStr != null && !companionCountStr.trim().isEmpty()) {
                try {
                    companionCount = Integer.parseInt(companionCountStr);
                } catch (NumberFormatException e) {
                    logger.warning("随行人员数量格式错误，默认为0");
                }
            }

            logger.info("获取到 " + companionCount + " 个随行人员");

            for (int i = 0; i < companionCount; i++) {
                String companionName = request.getParameter("companion[" + i + "][name]");
                String companionIdCard = request.getParameter("companion[" + i + "][idCard]");
                String companionPhone = request.getParameter("companion[" + i + "][phone]");

                if (companionName != null && !companionName.trim().isEmpty() &&
                        companionIdCard != null && !companionIdCard.trim().isEmpty() &&
                        companionPhone != null && !companionPhone.trim().isEmpty()) {

                    SocialCompanion companion = new SocialCompanion();
                    companion.setName(companionName.trim());
                    companion.setIdCard(companionIdCard.trim());
                    companion.setPhone(companionPhone.trim());
                    companions.add(companion);
                }
            }
            logger.info("成功处理 " + companions.size() + " 个随行人员");

            logger.log(Level.INFO, "已获取数据库连接");

            UserDao userDAO = new UserDao();
            AppointmentDao appointmentDAO = new AppointmentDao();

            SocialUser existingUser = userDAO.getSocialUser(idCard, applicantName);
            if (existingUser == null) {
                userDAO.addSocialUser(user);
                logger.log(Level.INFO, "社会用户创建成功");
            }

            appointmentDAO.addSocialAppointment(appointment, companions);
            logger.log(Level.INFO, "社会预约信息保存成功");

            request.setAttribute("message", "预约申请已成功提交！您的预约ID是: " + appointmentId);
            request.setAttribute("notice", "注意：申请成功后请耐心等待审核,审核通过后可以查看接待人及其联系方式。");
            request.getRequestDispatcher("user/appointment_succeed.jsp").forward(request, response);

        } catch (Exception e) {
            logger.log(Level.SEVERE, "处理请求时发生错误", e);
            request.setAttribute("error", "系统错误，请稍后重试");
            request.getRequestDispatcher("user/appointment_failed.jsp").forward(request, response);
        }
    }

    // 生成唯一的预约ID
    private String generateAppointmentId() {
        return "SOC" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}