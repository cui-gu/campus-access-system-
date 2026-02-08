package com.user.servlet;

import com.platform.Dao.BlacklistDao;
import com.platform.Dao.DepartmentDao;
import com.user.Dao.CompanionDao;
import com.user.Dao.UserDao;
import com.user.Dao.AppointmentDao;
import com.user.Util.SM4Util;
import com.user.model.OfficialAppointment;
import com.user.model.OfficialCompanion;
import com.user.model.OfficialUser;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet(name = "OfficialAppointmentServle", urlPatterns = {"/officialAppointment.do"})
public class OfficialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm");
    private static final Logger logger = Logger.getLogger(OfficialAppointmentServlet.class.getName());
    private BlacklistDao blacklistDao = new BlacklistDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DepartmentDao departmentDao = new DepartmentDao();
        try {
            List<String> departmentNames = departmentDao.getAllDepartmentNames();
            request.setAttribute("departmentNames", departmentNames);
        } catch (Exception e) {
            e.printStackTrace();
        }
        RequestDispatcher rd = request.getRequestDispatcher("/user/official_appointment.jsp");

        rd.forward(request, response);
    }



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
            String officialDepartment = request.getParameter("officialDepartment");
            String officialReason = request.getParameter("officialReason");

            if (officialDepartment == null || officialDepartment.trim().isEmpty() ||
                    officialReason == null || officialReason.trim().isEmpty()) {
                request.setAttribute("error", "公务访问信息不能为空");
                request.getRequestDispatcher("/user/appointment_failed.jsp").forward(request, response);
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
            if (visitorCountStr != null) { // 先判断是否存在参数
                String trimmedValue = visitorCountStr.trim();
                if (!trimmedValue.isEmpty()) { // 再判断是否非空字符串
                    try {
                        visitorCount = Integer.parseInt(trimmedValue);
                        if (visitorCount < 1) {
                            visitorCount = 1;
                            logger.warning("访客数量小于1，已自动设置为1");
                        }
                    } catch (NumberFormatException e) {
                        logger.warning("访客数量格式错误，使用默认值1");
                    }
                }
            }
            logger.info("最终访客数量: " + visitorCount); // 确认日志输出


            // 4. 解析日期和时间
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

            // 5. 生成预约ID
            String appointmentId = generateAppointmentId();

            // 6. 创建预约对象
            OfficialAppointment appointment = new OfficialAppointment();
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
            appointment.setAuditStatus(0); // 待审核
            appointment.setApplyDate(new Date());
            appointment.setOfficialDepartment(officialDepartment);
            appointment.setOfficialReason(officialReason);

            // 7. 创建用户对象
            OfficialUser user = new OfficialUser();
            user.setName(applicantName);
            user.setIdCard(idCard);
            user.setAppointmentDate(appointmentDate);
            user.setPhone(phone);
            user.setVisitorCount(visitorCount);
            user.setAuditStatus(0);

            // 8. 处理随行人员
            List<OfficialCompanion> companions = new ArrayList<>();
            int companionCount = 0;
            while (true) {
                String companionName = request.getParameter("companion[" + companionCount + "][name]");
                if (companionName == null || companionName.trim().isEmpty()) break;

                OfficialCompanion companion = new OfficialCompanion();
                companion.setName(companionName);
                companion.setIdCard(request.getParameter("companion[" + companionCount + "][idCard]"));
                companion.setPhone(request.getParameter("companion[" + companionCount + "][phone]"));
                companions.add(companion);
                companionCount++;
            }

            // 9. 获取数据库连接（自动提交模式）
            logger.log(Level.INFO, "已获取数据库连接（自动提交模式）");


            // 10. 执行数据库操作（每个操作自动提交）
            UserDao userDAO = new UserDao();
            AppointmentDao appointmentDAO = new AppointmentDao();
            CompanionDao companionDAO = new CompanionDao();

            // 检查用户是否存在，不存在则创建（自动提交模式下直接执行）
            OfficialUser existingUser = userDAO.getOfficialUser(idCard, applicantName);
            if (existingUser == null) {
                userDAO.addOfficialUser(user);
                logger.log(Level.INFO, "公务用户创建成功");
            }

            // 保存预约信息
            appointmentDAO.addOfficialAppointment(appointment, companions);
            logger.log(Level.INFO, "公务预约信息保存成功");


            // 11. 处理成功响应
            request.setAttribute("message", "公务预约申请已成功提交！您的预约ID是: " + appointmentId);
            request.setAttribute("notice", "注意：申请成功后请耐心等待审核,审核通过后可以查看接待人及其联系方式。");
            request.getRequestDispatcher("/user/appointment_succeed.jsp").forward(request, response);

        } catch (Exception e) {
            logger.log(Level.SEVERE, "处理请求时发生错误", e);
            request.setAttribute("error", "系统错误，请稍后重试");
            request.getRequestDispatcher("/user/appointment_failed.jsp").forward(request, response);
        }
    }

    // 生成唯一的预约ID
    private String generateAppointmentId() {
        return "OFF" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}