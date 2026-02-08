package com.platform.controller.officialAppointment;

import com.platform.Dao.DaoException;
import com.platform.Dao.OfficialAppointmentDao;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/statisticsOfficialAppointment.do")
public class StatisticsOfficialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OfficialAppointmentDao appointmentDao = new OfficialAppointmentDao();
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
        String yearMonth = request.getParameter("yearMonth");
        String campus = request.getParameter("tcampus");
        String officialDepartment = request.getParameter("tofficialDepartment");
        String statType = request.getParameter("statType");

        // 打印调试信息
        System.out.println("统计参数: yearMonth=" + yearMonth + ", campus=" + campus
                + ", officialDepartment=" + officialDepartment + ", statType=" + statType);

        // 如果前端没有传递statType，则默认使用申请日期统计
        if (statType == null || statType.isEmpty()) {
            statType = "apply";
        }

        // 从 Session 获取管理员权限信息
        HttpSession session = request.getSession();
        String currentUserRole = (String) session.getAttribute("adminRole");
        Boolean officalRightObj = (Boolean) session.getAttribute("officalRight");
        boolean officalRight = (officalRightObj != null) ? officalRightObj : false;
        String currentUserDepartment = null;

        // 权限检查
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            currentUserDepartment = (String) session.getAttribute("deptName");
            System.out.println("当前用户部门权限: " + currentUserDepartment);
        }

        // 设置统计周期显示文本
        String statPeriod = "全部月份";
        String startDateStr = null;
        String endDateStr = null;

        // 如果选择了月份，则解析并计算日期范围
        if (yearMonth != null && !yearMonth.isEmpty()) {
            try {
                Calendar calendar = Calendar.getInstance();
                SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

                Date monthDate = monthFormat.parse(yearMonth);
                calendar.setTime(monthDate);

                // 计算当月第一天和最后一天
                calendar.set(Calendar.DAY_OF_MONTH, 1);
                startDateStr = dateFormat.format(calendar.getTime());
                calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
                endDateStr = dateFormat.format(calendar.getTime());

                statPeriod = yearMonth.replace("-", "年") + "月";
            } catch (ParseException e) {
                request.setAttribute("message", "日期格式错误，请选择正确的年月（如：2025-05）");
                request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
                return;
            }
        }

        // 统计结果变量
        int totalApplyCount = 0;       // 总申请次数
        int totalApplyPersons = 0;     // 总申请人次
        int totalAppointmentCount = 0; // 总预约次数
        int totalAppointmentPersons = 0; // 总预约人次
        List<OfficialAppointmentDao.CampusAppointmentCount> campusCounts = new ArrayList<>();
        List<OfficialAppointmentDao.DepartmentAppointmentCount> departmentCounts = new ArrayList<>();

        try {
            if ("apply".equals(statType)) {
                // 按申请日期统计
                totalApplyCount = appointmentDao.countAppointmentsByApplyMonth(
                        yearMonth, campus, officialDepartment,
                        currentUserRole, currentUserDepartment, officalRight);
                totalApplyPersons = appointmentDao.countPersonsByApplyMonth(
                        yearMonth, campus, officialDepartment,
                        currentUserRole, currentUserDepartment, officalRight);

                // 校区统计
                campusCounts = appointmentDao.countAppointmentsByCampus(
                        yearMonth, campus, currentUserRole,
                        currentUserDepartment, officalRight);

                // 部门统计
                departmentCounts = appointmentDao.countAppointmentsByDepartment(
                        yearMonth, campus, currentUserRole,
                        currentUserDepartment, officalRight);

            } else {
                // 按预约日期统计
                totalAppointmentCount = appointmentDao.countAppointmentsByAppointmentMonth(
                        yearMonth, campus, officialDepartment,
                        currentUserRole, currentUserDepartment, officalRight);
                totalAppointmentPersons = appointmentDao.countPersonsByAppointmentMonth(
                        yearMonth, campus, officialDepartment,
                        currentUserRole, currentUserDepartment, officalRight);

                // 校区统计
                campusCounts = appointmentDao.countAppointmentsByCampus(
                        yearMonth, campus, currentUserRole,
                        currentUserDepartment, officalRight);

                // 部门统计
                departmentCounts = appointmentDao.countAppointmentsByDepartment(
                        yearMonth, campus, currentUserRole,
                        currentUserDepartment, officalRight);
            }

            // 打印统计结果（用于调试）
            System.out.println("统计结果: statType=" + statType);
            System.out.println("总申请次数: " + totalApplyCount);
            System.out.println("总申请人次: " + totalApplyPersons);
            System.out.println("总预约次数: " + totalAppointmentCount);
            System.out.println("总预约人次: " + totalAppointmentPersons);
            System.out.println("校区统计数量: " + campusCounts.size());
            System.out.println("部门统计数量: " + departmentCounts.size());

        } catch (DaoException e) {
            e.printStackTrace();
            request.setAttribute("message", "统计失败：" + e.getMessage());
            request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
            return;
        }

        // 根据统计类型确定最终显示的预约次数和人次
        int finalAppointmentCount = "apply".equals(statType) ? totalApplyCount : totalAppointmentCount;
        int finalAppointmentPersons = "apply".equals(statType) ? totalApplyPersons : totalAppointmentPersons;

        // 计算校区和部门统计的总人次（用于验证）
        int campusTotalPersons = campusCounts.stream().mapToInt(OfficialAppointmentDao.CampusAppointmentCount::getCount).sum();
        int departmentTotalPersons = departmentCounts.stream().mapToInt(OfficialAppointmentDao.DepartmentAppointmentCount::getCount).sum();

        System.out.println("校区统计总人次: " + campusTotalPersons);
        System.out.println("部门统计总人次: " + departmentTotalPersons);

        // 将结果存入 Request
        request.setAttribute("totalApplyCount", totalApplyCount);
        request.setAttribute("totalApplyPersons", totalApplyPersons);
        request.setAttribute("totalAppointmentCount", totalAppointmentCount);
        request.setAttribute("totalAppointmentPersons", totalAppointmentPersons);
        request.setAttribute("campusCounts", gson.toJson(campusCounts));
        request.setAttribute("departmentCounts", gson.toJson(departmentCounts));
        request.setAttribute("statPeriod", statPeriod);
        request.setAttribute("statType", statType);
        request.setAttribute("yearMonth", yearMonth);
        request.setAttribute("campus", campus);
        request.setAttribute("officialDepartment", officialDepartment);

        // 使用最终计算的统计值
        request.setAttribute("appointmentCount", finalAppointmentCount);
        request.setAttribute("appointmentPersons", finalAppointmentPersons);
        request.setAttribute("personCount", finalAppointmentPersons);

        // 转发到 JSP 页面
        request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
    }
}