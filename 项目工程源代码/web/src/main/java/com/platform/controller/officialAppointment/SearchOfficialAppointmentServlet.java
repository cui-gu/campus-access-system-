package com.platform.controller.officialAppointment;

import com.platform.Dao.DaoException;
import com.platform.Dao.OfficialAppointmentDao;
import com.platform.Dao.OperationLogDao;
import com.platform.model.OfficialAppointment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet("/officialAppointmentList.do")
public class SearchOfficialAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OfficialAppointmentDao dao = new OfficialAppointmentDao();
    private OperationLogDao logDao = new OperationLogDao();


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置请求和响应的编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        long startTime = System.currentTimeMillis();
        HttpSession session = request.getSession();
        String currentUser = (String) session.getAttribute("admin");
        String adminName = (String) session.getAttribute("adminName");
        String ipAddress = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");
        String result = "FAIL";
        String errorMessage = null;

        // 从Session获取当前管理员信息
        String currentUserRole = (String) session.getAttribute("adminRole");
        String currentUserDepartment = null;
        Boolean officalRight = false;

        if ("dept_admin".equals(currentUserRole)) {
            currentUserDepartment = (String) session.getAttribute("deptName");
            officalRight = (Boolean) session.getAttribute("officalRight");
        }

        // 获取查询参数
        String applyDateStr = request.getParameter("applyDate");
        String appointmentDateStr = request.getParameter("appointmentDate");
        String campus = request.getParameter("campus");
        String unit = request.getParameter("unit");
        String applicantName = request.getParameter("applicantName");
        String idCard = request.getParameter("idCard");
        String officialDepartment = request.getParameter("officialDepartment");
        String officialHost = request.getParameter("officialHost");

        // 直接解析为Integer类型
        Integer auditStatus = null;
        String auditStatusStr = request.getParameter("auditStatus");
        if (auditStatusStr != null && !auditStatusStr.isEmpty()) {
            try {
                auditStatus = Integer.parseInt(auditStatusStr);
                // 验证状态值有效性
                if (auditStatus < 0 || auditStatus > 2) {
                    request.setAttribute("message", "无效的审核状态值，请选择正确的状态");
                    request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
                    return;
                }
            } catch (NumberFormatException e) {
                request.setAttribute("message", "审核状态格式错误，请选择正确的状态");
                request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
                return;
            }
        }

        // 处理日期转换
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date applyDate = null;
        Date appointmentDate = null;

        try {
            if (applyDateStr != null && !applyDateStr.isEmpty()) {
                applyDate = sdf.parse(applyDateStr);
            }
            if (appointmentDateStr != null && !appointmentDateStr.isEmpty()) {
                appointmentDate = sdf.parse(appointmentDateStr);
            }
        } catch (ParseException e) {
            request.setAttribute("message", "日期格式错误，请使用YYYY-MM-DD格式");
            request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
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

        // 调用DAO执行查询（传递Integer类型的auditStatus）
        List<OfficialAppointment> appointmentList = new ArrayList<>();
        int totalCount = 0;

        try {
            appointmentList = dao.searchOfficialAppointments(
                    applyDate, appointmentDate, campus, unit, applicantName, idCard,
                    officialDepartment, officialHost, auditStatus,
                    currentUserRole, currentUserDepartment, officalRight,
                    pageNum, pageSize);

            totalCount = dao.getTotalCount(
                    applyDate, appointmentDate, campus, unit, applicantName, idCard,
                    officialDepartment, officialHost, auditStatus,
                    currentUserRole, currentUserDepartment, officalRight);
            result = "SUCCESS";
        } catch (DaoException e) {
            e.printStackTrace();
            errorMessage = "查询预约失败，请稍后再试";
            request.setAttribute("message", errorMessage);
            request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
            return;
        }

        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(currentUser, adminName, "VIEW_APPOINTMENT", "用户查看公务预约信息", ipAddress, userAgent, executionTime, result, errorMessage);
        } catch (DaoException e) {
            e.printStackTrace();
        }

        // 生成表格HTML
        StringBuilder tableBuilder = new StringBuilder();
        if (!appointmentList.isEmpty()) {
            tableBuilder.append("<table class=\"min-w-full divide-y divide-neutral-200\">");
            tableBuilder.append("<thead class=\"bg-neutral-50\">");
            tableBuilder.append("<tr>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">申请日期</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">预约校区</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">预约日期</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">进校时间</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">所在单位</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">姓名</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">公务部门</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">接待人</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">状态</th>");
            tableBuilder.append("<th scope=\"col\" class=\"px-6 py-3 text-right text-xs font-medium text-neutral-500 uppercase tracking-wider\">操作</th>");
            tableBuilder.append("</tr>");
            tableBuilder.append("</thead>");
            tableBuilder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");

            for (OfficialAppointment appt : appointmentList) {
                tableBuilder.append("<tr class=\"table-row-animate\">");
                // 申请日期
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getApplyDate() != null ? sdf.format(appt.getApplyDate()) : "");
                tableBuilder.append("</td>");
                // 校区
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getCampus());
                tableBuilder.append("</td>");
                // 预约日期
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getAppointmentDate() != null ? sdf.format(appt.getAppointmentDate()) : "");
                tableBuilder.append("</td>");
                // 进校时间
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getEntryTime());
                tableBuilder.append("</td>");
                // 单位
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getUnit());
                tableBuilder.append("</td>");
                // 姓名
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getApplicantName());
                tableBuilder.append("</td>");
                // 公务部门
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                tableBuilder.append(appt.getOfficialDepartment());
                tableBuilder.append("</td>");
                // 接待人单元格（修改为链接）
                String contextPath = request.getContextPath(); // 获取上下文路径

                if (appt.getOfficialHost() == null&&appt.getAuditStatus()!=2) {
                    tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                    tableBuilder.append("<a href=\"" + contextPath + "/platform/officialAppointment/addHost.jsp?appointmentId=" + appt.getAppointmentId() + "\"");
                    tableBuilder.append("   class=\"bg-blue-500 hover:bg-blue-700 text-white font-medium py-1 px-3 rounded transition-all duration-200 flex items-center\">");
                    tableBuilder.append("   <i class=\"fa fa-plus mr-1\"></i> 添加接待人");
                    tableBuilder.append("</a>");
                    tableBuilder.append("</td>");
                }else if (appt.getAuditStatus()==2) {
                    tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                    tableBuilder.append(" ");
                    tableBuilder.append("</td>");
                }
                else {
                    tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                    tableBuilder.append(appt.getOfficialHost());
                    tableBuilder.append("</td>");
                }
                // 状态
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap\">");
                String statusClass = "";
                String statusText = "";
                int status = appt.getAuditStatus();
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
                        statusText = "未知";
                        statusClass = "bg-gray-100 text-gray-800";
                }
                tableBuilder.append("<span class=\"px-2 inline-flex text-xs leading-5 font-semibold rounded-full " + statusClass + "\">");
                tableBuilder.append(statusText);
                tableBuilder.append("</span>");
                tableBuilder.append("</td>");
                // 操作按钮
                tableBuilder.append("<td class=\"px-6 py-4 whitespace-nowrap text-right text-sm font-medium\">");
                tableBuilder.append("<a href=\"" + contextPath + "/officialAppointmentDetail.do?appointmentId=" + appt.getAppointmentId() + "\"");
                tableBuilder.append(" class=\"text-primary hover:text-primary/80\">详情</a>");

                // 根据权限显示审核按钮
                if (("school_admin".equals(currentUserRole) ||
                        ("dept_admin".equals(currentUserRole) && officalRight)) && status == 0) {
                    tableBuilder.append("&nbsp;&nbsp;");
                    tableBuilder.append("<a href=\"" + contextPath + "/officialAppointmentAudit.do?appointmentId=" + appt.getAppointmentId() + "&auditStatus=1\"");
                    tableBuilder.append(" class=\"text-green-600 hover:text-green-800\">通过</a>");
                    tableBuilder.append("&nbsp;&nbsp;");
                    tableBuilder.append("<a href=\"" + contextPath + "/officialAppointmentAudit.do?appointmentId=" + appt.getAppointmentId() + "&auditStatus=2\"");
                    tableBuilder.append(" class=\"text-red-600 hover:text-red-800\">拒绝</a>");
                }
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
                tableBuilder.append("/officialAppointmentList.do?pageNum=");
                tableBuilder.append(pageNum-1);

                // 保留查询参数
                appendQueryParams(request, tableBuilder, auditStatus);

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
                    tableBuilder.append("/officialAppointmentList.do?pageNum=");
                    tableBuilder.append(i);

                    // 保留查询参数
                    appendQueryParams(request, tableBuilder, auditStatus);

                    tableBuilder.append("\" class=\"bg-white border-neutral-300 text-neutral-500 hover:bg-neutral-50 relative inline-flex items-center px-4 py-2 border text-sm font-medium\">");
                    tableBuilder.append(i);
                    tableBuilder.append("</a>");
                }
            }

            // 下一页按钮
            if (pageNum < totalPages) {
                tableBuilder.append("<a href=\"");
                tableBuilder.append(request.getContextPath());
                tableBuilder.append("/officialAppointmentList.do?pageNum=");
                tableBuilder.append(pageNum+1);

                // 保留查询参数
                appendQueryParams(request, tableBuilder, auditStatus);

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
        request.getRequestDispatcher("/platform/officialAppointment/officialAppointmentManage.jsp").forward(request, response);
    }

    // 辅助方法：将查询参数追加到URL中（修改为接收Integer类型的auditStatus）
    private void appendQueryParams(HttpServletRequest request, StringBuilder builder, Integer auditStatus) {
        String applyDate = request.getParameter("applyDate");
        String appointmentDate = request.getParameter("appointmentDate");
        String campus = request.getParameter("campus");
        String unit = request.getParameter("unit");
        String applicantName = request.getParameter("applicantName");
        String idCard = request.getParameter("idCard");
        String officialDepartment = request.getParameter("officialDepartment");
        String officialHost = request.getParameter("officialHost");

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

        if (applicantName != null && !applicantName.isEmpty()) {
            builder.append("&applicantName=").append(applicantName);
            hasParam = true;
        }

        if (idCard != null && !idCard.isEmpty()) {
            builder.append("&idCard=").append(idCard);
            hasParam = true;
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            builder.append("&officialDepartment=").append(officialDepartment);
            hasParam = true;
        }

        if (officialHost != null && !officialHost.isEmpty()) {
            builder.append("&officialHost=").append(officialHost);
            hasParam = true;
        }

        // 追加auditStatus参数（如果有值）
        if (auditStatus != null) {
            builder.append("&auditStatus=").append(auditStatus);
        }
    }
}