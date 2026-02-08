package com.platform.controller.socialAppointment;

import com.platform.Dao.DaoException;
import com.platform.Dao.SocialAppointmentDao;
import com.platform.Dao.SocialAppointmentDao.CampusAppointmentCount;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

@WebServlet("/statisticsSocialAppointment.do")
public class StatisticsSocialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Gson gson = new Gson();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置请求和响应的编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取统计参数
        String statMonthStr = request.getParameter("statMonth");
        String statCampus = request.getParameter("statCampus");
        String statType = request.getParameter("statType"); // 统计类型：apply(申请月度)或appointment(预约月度)

        // 验证统计类型
        if (statType == null || (!statType.equals("apply") && !statType.equals("appointment"))) {
            statType = "appointment"; // 默认使用预约月度
        }

        // 设置默认统计月份为全部
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        String startDateStr = null;
        String endDateStr = null;
        String statPeriod = "全部";

        if (statMonthStr != null && !statMonthStr.isEmpty()) {
            try {
                // 解析选择的年月
                Calendar calendar = Calendar.getInstance();
                Date monthDate = monthFormat.parse(statMonthStr);
                calendar.setTime(monthDate);

                // 获取当月第一天和最后一天
                calendar.set(Calendar.DAY_OF_MONTH, 1);
                startDateStr = dateFormat.format(calendar.getTime());

                calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
                endDateStr = dateFormat.format(calendar.getTime());

                // 设置统计周期显示
                statPeriod = statMonthStr + "月";
            } catch (ParseException e) {
                request.setAttribute("message", "日期格式错误，请重新选择");
                request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
                return;
            }
        }

        // 调用DAO执行统计
        SocialAppointmentDao dao = new SocialAppointmentDao();
        int appointmentCount = 0;
        int personCount = 0;
        ArrayList<CampusAppointmentCount> campusData = null;

        try {
            // 根据统计类型选择不同的统计方法
            if ("apply".equals(statType)) {
                // 按申请日期统计
                appointmentCount = dao.countAppointmentsByApplyPeriod(startDateStr, endDateStr, statCampus);
                personCount = dao.countPersonsByApplyPeriod(startDateStr, endDateStr, statCampus);

                if (statCampus == null || statCampus.isEmpty()) {
                    campusData = dao.countAppointmentsByCampusApplyPeriod(startDateStr, endDateStr);
                } else {
                    campusData = new ArrayList<>();
                    CampusAppointmentCount item = new CampusAppointmentCount(statCampus, appointmentCount);
                    campusData.add(item);
                }
            } else {
                // 按预约日期统计（默认）
                appointmentCount = dao.countAppointmentsByPeriod(startDateStr, endDateStr, statCampus);
                personCount = dao.countPersonsByPeriod(startDateStr, endDateStr, statCampus);

                if (statCampus == null || statCampus.isEmpty()) {
                    campusData = dao.countAppointmentsByCampus(startDateStr, endDateStr);
                } else {
                    campusData = new ArrayList<>();
                    CampusAppointmentCount item = new CampusAppointmentCount(statCampus, appointmentCount);
                    campusData.add(item);
                }
            }
        } catch (DaoException e) {
            e.printStackTrace();
            request.setAttribute("message", "统计失败，请稍后再试");
            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
            return;
        }

        // 将统计结果存入request
        request.setAttribute("appointmentCount", appointmentCount);
        request.setAttribute("personCount", personCount);
        request.setAttribute("statPeriod", statPeriod);
        request.setAttribute("campusData", campusData);
        request.setAttribute("campusDataJson", gson.toJson(campusData));
        request.setAttribute("statType", statType);
        request.setAttribute("defaultMonth", statMonthStr); // 返回选择的月份

        // 转发回JSP页面
        request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
    }
}