package com.platform.controller.officialAppointment;

import com.platform.Dao.OfficialAppointmentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 保存接待人信息的Servlet
 */
@WebServlet("/saveHost.do")
public class SaveHostServlet extends HttpServlet {
    private OfficialAppointmentDao appointmentDao = new OfficialAppointmentDao();
    String message = null;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置请求和响应的字符编码
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        try {
            // 获取表单参数
            String appointmentId = request.getParameter("appointmentId");
            String hostName = request.getParameter("hostName");
            String hostContact = request.getParameter("hostContact");
            boolean success = appointmentDao.addHost(appointmentId, hostName, hostContact);
            if (success) {
                message = "<li>dept admin edited successfully!</li>";
                response.sendRedirect(request.getContextPath() + "/platform/officialAppointment/officialAppointmentManage.jsp");
                message = "<li>dept admin edited failed!</li>";
            }
        } catch (Exception e) {
            System.out.println(e);
            message = "<li>dept admin edited failed!</li>" + e;
        }


    }
}