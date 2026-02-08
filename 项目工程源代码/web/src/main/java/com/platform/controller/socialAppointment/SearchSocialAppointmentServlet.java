package com.platform.controller.socialAppointment;

import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.Dao.SocialAppointmentDao;
import com.platform.model.SocialAppointment;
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


@WebServlet("/searchSocialAppointment.do")
public class SearchSocialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OperationLogDao logDao = new OperationLogDao(); // 添加日志DAO实例


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        long startTime = System.currentTimeMillis(); // 记录开始时间
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取当前用户信息
        String currentUser = (String) request.getSession().getAttribute("admin");
        String adminName = (String) request.getSession().getAttribute("adminName");

        String ipAddress = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");
        String result = "FAIL";
        String errorMessage = null;
        // 获取查询参数
        String applyDateStr = request.getParameter("applyDate");
        String appointmentDateStr = request.getParameter("appointmentDate");
        String campus = request.getParameter("campus");
        String unit = request.getParameter("unit");
        String applicantName = request.getParameter("name");
        String idCard = request.getParameter("idCard");

        // 处理日期转换
        Date applyDate = null;
        Date appointmentDate = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        try {
            if (applyDateStr != null && !applyDateStr.isEmpty()) {
                applyDate = sdf.parse(applyDateStr);
            }
            if (appointmentDateStr != null && !appointmentDateStr.isEmpty()) {
                appointmentDate = sdf.parse(appointmentDateStr);
            }
        } catch (ParseException e) {
            errorMessage = "日期格式错误，请使用YYYY-MM-DD格式";
            request.setAttribute("message", errorMessage);
            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);

            // 记录日志
            long executionTime = System.currentTimeMillis() - startTime;
            try {
                logDao.insertLog(currentUser, adminName, "SEARCH_SOCIAL_APPOINTMENT",
                        buildOperationContent(request), ipAddress, userAgent,
                        executionTime, result, errorMessage);
            } catch (DaoException ex) {
                ex.printStackTrace(); // 日志记录失败，打印异常
            }
            return;
        }

        // 设置分页参数
        int pageNum = 1;
        int pageSize = 10;

        try {
            if (request.getParameter("pageNum") != null) {
                pageNum = Integer.parseInt(request.getParameter("pageNum"));
            }
        } catch (NumberFormatException e) {
            // 默认为第一页
        }

        // 调用DAO执行查询
        SocialAppointmentDao dao = new SocialAppointmentDao();
        ArrayList<SocialAppointment> appointmentList = null;
        int totalCount = 0;

        try {
            appointmentList = dao.searchAppointments(
                    applyDate, appointmentDate, campus, unit, applicantName, idCard, null, pageNum, pageSize);

            totalCount = dao.getTotalCount(
                    applyDate, appointmentDate, campus, unit, applicantName, idCard, null);
            result = "SUCCESS";
        } catch (DaoException e) {
            e.printStackTrace();
            errorMessage = "查询预约失败，请稍后再试";
            request.setAttribute("message", errorMessage);
            request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);

            // 记录日志
            long executionTime = System.currentTimeMillis() - startTime;
            try {
                logDao.insertLog(currentUser, adminName, "SEARCH_SOCIAL_APPOINTMENT",
                        buildOperationContent(request), ipAddress, userAgent,
                        executionTime, result, errorMessage);
            } catch (DaoException ex) {
                ex.printStackTrace(); // 日志记录失败，打印异常
            }
            return;
        }

        // 生成表格HTML
        StringBuilder tableBuilder = new StringBuilder();
        if (appointmentList != null && !appointmentList.isEmpty()) {
            tableBuilder.append("<table class=\"min-w-full divide-y divide-neutral-200\">");
            tableBuilder.append("<thead class=\"bg-neutral-50\">");
            tableBuilder.append("<tr>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">申请日期</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">预约校区</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">预约日期</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">进校时间</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">所在单位</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">姓名</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">状态</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-right text-xs font-medium text-neutral-500 uppercase tracking-wider\">操作</th>");
            tableBuilder.append("</tr>");
            tableBuilder.append("</thead>");
            tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");

            for (SocialAppointment appointment : appointmentList) {
                tableBuilder.append("<tr class=\"table-row-animate\">");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getApplyDate() != null ?
                        new SimpleDateFormat("yyyy-MM-dd").format(appointment.getApplyDate()) : "");
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getCampus());
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getAppointmentDate() != null ?
                        new SimpleDateFormat("yyyy-MM-dd").format(appointment.getAppointmentDate()) : "");
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getEntryTime());
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getUnit());
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appointment.getApplicantName());
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap\">");

                // 根据审核状态显示不同样式
                int status = appointment.getAuditStatus();
                String statusText = "";
                String statusClass = "";

                switch (status) {
                    case 0:
                        statusText = "待审核";
                        statusClass = "bg-yellow-100 text-yellow-800";
                        break;
                    case 1:
                        statusText = "已通过";
                        statusClass = "bg-green-100 text-green-800";
                        break;
                    case 2:
                        statusText = "已拒绝";
                        statusClass = "bg-red-100 text-red-800";
                        break;
                    default:
                        statusText = "未知状态";
                        statusClass = "bg-gray-100 text-gray-800";
                }

                tableBuilder.append("<span class=\"px-2 inline-flex text-xs leading-5 font-semibold rounded-full ");
                tableBuilder.append(statusClass);
                tableBuilder.append("\">");
                tableBuilder.append(statusText);
                tableBuilder.append("</span>");
                tableBuilder.append("</td>");
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-right text-sm font-medium\">");
                // 在 Servlet 或 JSP 脚本中
                String contextPath = request.getContextPath();
                String buttonHtml = "<button onclick=\"window.location.href='"
                        + contextPath
                        + "/socialAppointmentDetail.do?appointmentId="
                        + appointment.getAppointmentId()
                        + "'\">详情</button>";
                tableBuilder.append(buttonHtml);

                tableBuilder.append("</td>");
                tableBuilder.append("</tr>");
            }

            tableBuilder.append("</tbody>");
            tableBuilder.append("</table>");

            // 添加分页导航
            int totalPages = (totalCount + pageSize - 1) / pageSize;

            tableBuilder.append("<div class=\"mt-6 flex items-center justify-between border-t border-neutral-200 px-4 pt-5 sm:px-6\">");
            tableBuilder.append("<div class=\"flex-1 flex justify-between sm:hidden\">");
            tableBuilder.append("<a href=\"#\" class=\"relative inline-flex items-center px-4 py-2 border border-neutral-300 text-sm font-medium rounded-md text-neutral-700 bg-white hover:bg-neutral-50\">上一页</a>");
            tableBuilder.append("<a href=\"#\" class=\"ml-3 relative inline-flex items-center px-4 py-2 border border-neutral-300 text-sm font-medium rounded-md text-neutral-700 bg-white hover:bg-neutral-50\">下一页</a>");
            tableBuilder.append("</div>");
            tableBuilder.append("<div class=\"hidden sm:flex-1 sm:flex sm:items-center sm:justify-between\">");
            tableBuilder.append("<div>");
            tableBuilder.append("<p class=\"text-sm text-neutral-700\">");
            tableBuilder.append("显示第 <span class=\"font-medium\">");
            tableBuilder.append(Math.min((pageNum-1)*pageSize+1, totalCount));
            tableBuilder.append("</span> 至 <span class=\"font-medium\">");
            tableBuilder.append(Math.min(pageNum*pageSize, totalCount));
            tableBuilder.append("</span> 条，共 <span class=\"font-medium\">");
            tableBuilder.append(totalCount);
            tableBuilder.append("</span> 条记录");
            tableBuilder.append("</p>");
            tableBuilder.append("</div>");
            tableBuilder.append("<div>");
            tableBuilder.append("<nav class=\"relative z-0 inline-flex rounded-md shadow-sm -space-x-px\" aria-label=\"Pagination\">");

            // 上一页按钮
            if (pageNum > 1) {
                tableBuilder.append("<a href=\"");
                tableBuilder.append(request.getContextPath());
                tableBuilder.append("/searchSocialAppointment.do?pageNum=");
                tableBuilder.append(pageNum-1);

                // 保留查询参数
                appendQueryParams(request, tableBuilder);

                tableBuilder.append("\" class=\"relative inline-flex items-center px-2 py-2 rounded-l-md border border-neutral-300 bg-white text-sm font-medium text-neutral-500 hover:bg-neutral-50\">");
                tableBuilder.append("<span class=\"sr-only\">上一页</span>");
                tableBuilder.append("<i class=\"fa fa-chevron-left\"></i>");
                tableBuilder.append("</a>");
            } else {
                tableBuilder.append("<span class=\"relative inline-flex items-center px-2 py-2 rounded-l-md border border-neutral-300 bg-white text-sm font-medium text-neutral-300\">");
                tableBuilder.append("<span class=\"sr-only\">上一页</span>");
                tableBuilder.append("<i class=\"fa fa-chevron-left\"></i>");
                tableBuilder.append("</span>");
            }

            // 页码按钮
            int startPage = Math.max(1, pageNum - 2);
            int endPage = Math.min(totalPages, startPage + 4);

            for (int i = startPage; i <= endPage; i++) {
                if (i == pageNum) {
                    tableBuilder.append("<span class=\"z-10 bg-primary text-white relative inline-flex items-center px-4 py-2 border border-primary text-sm font-medium\">");
                    tableBuilder.append(i);
                    tableBuilder.append("</span>");
                } else {
                    tableBuilder.append("<a href=\"");
                    tableBuilder.append(request.getContextPath());
                    tableBuilder.append("/searchSocialAppointment.do?pageNum=");
                    tableBuilder.append(i);

                    // 保留查询参数
                    appendQueryParams(request, tableBuilder);

                    tableBuilder.append("\" class=\"bg-white border-neutral-300 text-neutral-500 hover:bg-neutral-50 relative inline-flex items-center px-4 py-2 border text-sm font-medium\">");
                    tableBuilder.append(i);
                    tableBuilder.append("</a>");
                }
            }

            // 下一页按钮
            if (pageNum < totalPages) {
                tableBuilder.append("<a href=\"");
                tableBuilder.append(request.getContextPath());
                tableBuilder.append("/searchSocialAppointment.do?pageNum=");
                tableBuilder.append(pageNum+1);

                // 保留查询参数
                appendQueryParams(request, tableBuilder);

                tableBuilder.append("\" class=\"relative inline-flex items-center px-2 py-2 rounded-r-md border border-neutral-300 bg-white text-sm font-medium text-neutral-500 hover:bg-neutral-50\">");
                tableBuilder.append("<span class=\"sr-only\">下一页</span>");
                tableBuilder.append("<i class=\"fa fa-chevron-right\"></i>");
                tableBuilder.append("</a>");
            } else {
                tableBuilder.append("<span class=\"relative inline-flex items-center px-2 py-2 rounded-r-md border border-neutral-300 bg-white text-sm font-medium text-neutral-300\">");
                tableBuilder.append("<span class=\"sr-only\">下一页</span>");
                tableBuilder.append("<i class=\"fa fa-chevron-right\"></i>");
                tableBuilder.append("</span>");
            }

            tableBuilder.append("</nav>");
            tableBuilder.append("</div>");
            tableBuilder.append("</div>");
            tableBuilder.append("</div>");
        } else {
            tableBuilder.append("<div class=\"bg-neutral-50 rounded-lg p-8 text-center\">");
            tableBuilder.append("<div class=\"text-neutral-400 mb-4\">");
            tableBuilder.append("<i class=\"fa fa-search text-4xl\"></i>");
            tableBuilder.append("</div>");
            tableBuilder.append("<h3 class=\"text-lg font-medium text-neutral-900 mb-2\">没有找到符合条件的预约记录</h3>");
            tableBuilder.append("<p class=\"text-sm text-neutral-500 mb-4\">请尝试调整查询条件后重试</p>");
            tableBuilder.append("<button onclick=\"document.getElementById('searchForm').reset()\" class=\"inline-flex items-center px-4 py-2 border border-neutral-300 shadow-sm text-sm font-medium rounded-md text-neutral-700 bg-white hover:bg-neutral-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary\">");
            tableBuilder.append("<i class=\"fa fa-refresh mr-1\"></i>重置查询条件");
            tableBuilder.append("</button>");
            tableBuilder.append("</div>");
        }

        // 将表格HTML存入request
        request.setAttribute("appointmentTable", tableBuilder.toString());

        // 转发回JSP页面
        request.getRequestDispatcher("/platform/socialAppointment/socialAppointmentManage.jsp").forward(request, response);
        // 记录成功日志
        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(currentUser, adminName, "SEARCH_SOCIAL_APPOINTMENT",
                    buildOperationContent(request), ipAddress, userAgent,
                    executionTime, result, null);
        } catch (DaoException e) {
            e.printStackTrace(); // 日志记录失败，打印异常
        }
    }
    // 辅助方法：构建操作内容详情
    private String buildOperationContent(HttpServletRequest request) {
        StringBuilder content = new StringBuilder();
        content.append("查询条件: ");

        String applyDate = request.getParameter("applyDate");
        String appointmentDate = request.getParameter("appointmentDate");
        String campus = request.getParameter("campus");
        String unit = request.getParameter("unit");
        String name = request.getParameter("name");
        String idCard = request.getParameter("idCard");
        String pageNum = request.getParameter("pageNum");

        content.append("申请日期=").append(applyDate != null ? applyDate : "");
        content.append(", 预约日期=").append(appointmentDate != null ? appointmentDate : "");
        content.append(", 校区=").append(campus != null ? campus : "");
        content.append(", 单位=").append(unit != null ? unit : "");
        content.append(", 申请人=").append(name != null ? name : "");
        content.append(", 身份证号=").append(idCard != null ? idCard : "");
        content.append(", 页码=").append(pageNum != null ? pageNum : "1");

        return content.toString();
    }
    // 辅助方法：将查询参数追加到URL中
    private void appendQueryParams(HttpServletRequest request, StringBuilder builder) {
        String applyDate = request.getParameter("applyDate");
        String appointmentDate = request.getParameter("appointmentDate");
        String campus = request.getParameter("campus");
        String unit = request.getParameter("unit");
        String name = request.getParameter("name");
        String idCard = request.getParameter("idCard");

        boolean hasParam = false;

        if (applyDate != null && !applyDate.isEmpty()) {
            builder.append("&applyDate=").append(applyDate);
            hasParam = true;
        }

        if (appointmentDate != null && !appointmentDate.isEmpty()) {
            builder.append("&appointmentDate=").append(appointmentDate);
            hasParam = true;
        }

        if (campus != null && !campus.isEmpty()) {
            builder.append("&campus=").append(campus);
            hasParam = true;
        }

        if (unit != null && !unit.isEmpty()) {
            builder.append("&unit=").append(unit);
            hasParam = true;
        }

        if (name != null && !name.isEmpty()) {
            builder.append("&name=").append(name);
            hasParam = true;
        }

        if (idCard != null && !idCard.isEmpty()) {
            builder.append("&idCard=").append(idCard);
            hasParam = true;
        }
    }
}