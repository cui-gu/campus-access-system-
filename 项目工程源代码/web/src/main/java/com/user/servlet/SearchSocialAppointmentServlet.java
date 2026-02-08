package com.user.servlet;

import com.platform.Dao.DaoException;
import com.user.Dao.UserDao;
import com.user.model.SocialUser;
import com.user.Util.QRCodeUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "SearchSocialAppointmentServlet", urlPatterns = {"/searchSocialAppointmentUser.do"})
public class SearchSocialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String idCard = request.getParameter("idCard");
        String name = request.getParameter("name");

        try {
            UserDao userDAO = new UserDao();
            List<SocialUser> userAppointments = userDAO.getAllSocialUserAppointments(idCard, name);

            if (userAppointments == null || userAppointments.isEmpty()) {
                request.setAttribute("error", "未找到该用户的预约记录");
                request.getRequestDispatcher("/user/search_failed.jsp").forward(request, response);
                return;
            }

            List<SocialUser> processedAppointments = new ArrayList<>();

            for (SocialUser appointment : userAppointments) {
                appointment.setName(desensitizeName(appointment.getName()));
                appointment.setPhone(desensitizePhone(appointment.getPhone()));

                Date appointmentDate = appointment.getAppointmentDate();
                boolean isWithinValidity = isAppointmentValid(appointmentDate);

                String qrCodeContent = generateQRCodeContent(appointment.getId(), isWithinValidity);
                String qrCodeBase64 = QRCodeUtil.generateQRCodeBase64(qrCodeContent);

                appointment.setQrCodeBase64(qrCodeBase64);
                appointment.setValid(isWithinValidity);

                processedAppointments.add(appointment);
            }


            request.setAttribute("appointments", processedAppointments);
            request.setAttribute("dName", desensitizeName(name));

            request.getRequestDispatcher("/user/social_appointment_result.jsp").forward(request, response);

        } catch (com.user.Dao.DaoException e) {
            e.printStackTrace();
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/user/search_failed.jsp").forward(request, response);
        }
    }

    // 姓名脱敏处理
    private String desensitizeName(String name) {
        if (name == null || name.length() == 0) return "";
        int length = name.length();
        if (length == 1) return name;
        if (length == 2) return name.charAt(0) + "*";
        return name.charAt(0) + "**" + name.substring(length-1);
    }

    // 手机号脱敏处理
    private String desensitizePhone(String phone) {
        if (phone == null || phone.length() < 7) return "";
        return phone.substring(0, 3) + "****" + phone.substring(phone.length()-4);
    }

    // 检查预约时间有效性（当前时间是否在进校时间之后，假设有效期为预约当天24点前）
    private boolean isAppointmentValid(Date appointmentDate) {
        if (appointmentDate == null) return false;
        Date now = new Date();
        return now.before(appointmentDate) || now.compareTo(appointmentDate) <= 0; // 可根据实际业务调整
    }

    // 生成二维码内容（示例格式：用户ID_有效性_时间戳）
    private String generateQRCodeContent(int userId, boolean isValid) {
        return String.format("USER_%d_%s_%d", userId, isValid ? "VALID" : "INVALID", System.currentTimeMillis());
    }
}