package com.platform.controller.blacklist;

import com.platform.Dao.BlacklistDao;
import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.model.Blacklist;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/blacklistQuery.do")
public class BlacklistQueryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OperationLogDao logDao = new OperationLogDao();
    private BlacklistDao blacklistDao = new BlacklistDao();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
        String action = request.getParameter("action");
        String userId = request.getParameter("userId");
        String userName = request.getParameter("userName");
        String reasonKeyword = request.getParameter("reasonKeyword");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String pageNumStr = request.getParameter("pageNum");

        // 处理移除操作
        if ("remove".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                if (blacklistDao.removeFromBlacklist(id)) {
                    result = "SUCCESS";
                    errorMessage = "成功移除黑名单记录";
                    blacklistDao.renumberBlacklist();
                } else {
                    errorMessage = "移除失败，请重试";
                }
            } catch (Exception e) {
                errorMessage = "移除操作异常: " + e.getMessage();
            }
        }

        // 处理日期条件
        Date startDate = null;
        Date endDate = null;
        try {
            if (startDateStr != null && !startDateStr.isEmpty()) {
                startDate = dateFormat.parse(startDateStr);
            }
            if (endDateStr != null && !endDateStr.isEmpty()) {
                endDate = dateFormat.parse(endDateStr);
                endDate = new Date(endDate.getTime() + 24 * 60 * 60 * 1000 - 1);
            }
        } catch (ParseException e) {
            errorMessage = "日期格式错误，请使用YYYY-MM-DD格式";
            logAndForward(request, response, errorMessage, startTime, currentUser, adminName, ipAddress, userAgent, result);
            return;
        }

        // 设置分页参数
        int pageNum = 1;
        int pageSize = 5;
        try {
            if (pageNumStr != null && !pageNumStr.isEmpty()) {
                pageNum = Integer.parseInt(pageNumStr);
            }
        } catch (NumberFormatException e) {
            // 默认为第一页
        }

        // 调用DAO执行查询
        List<Blacklist> blacklistList = null;
        int totalCount = 0;
        try {
            blacklistList = blacklistDao.getBlacklistByPage(
                    userId, userName, reasonKeyword, startDate, endDate, pageNum, pageSize);
            totalCount = blacklistDao.getTotalCount(userId, userName, reasonKeyword, startDate, endDate);
            result = "SUCCESS";
        } catch (DaoException e) {
            e.printStackTrace();
            errorMessage = "查询黑名单失败，请稍后再试";
            logAndForward(request, response, errorMessage, startTime, currentUser, adminName, ipAddress, userAgent, result);
            return;
        }

        // 生成表格和分页HTML
        String tableHtml = generateTableAndPagination(blacklistList, totalCount, pageNum, pageSize, request);

        // 将结果存入request
        request.setAttribute("blacklistTable", tableHtml);
        request.setAttribute("message", errorMessage);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("pageNum", pageNum);
        request.setAttribute("totalPages", (totalCount + pageSize - 1) / pageSize);

        // 转发到JSP页面
        request.getRequestDispatcher("/platform/blacklist/blacklistManage.jsp").forward(request, response);

        // 记录日志
        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(currentUser, adminName, "SEARCH_BLACKLIST",
                    buildOperationContent(request), ipAddress, userAgent,
                    executionTime, result, errorMessage);
        } catch (DaoException e) {
            e.printStackTrace();
        }
    }

    // 生成表格和分页HTML
    private String generateTableAndPagination(List<Blacklist> blacklistList, int totalCount, int pageNum, int pageSize, HttpServletRequest request) {
        StringBuilder builder = new StringBuilder();

        if (blacklistList != null && !blacklistList.isEmpty()) {
            // 计算分页信息
            int totalPages = (totalCount + pageSize - 1) / pageSize;
            int startIndex = (pageNum - 1) * pageSize + 1;

            // 表格头部（确保只有一个tr包含所有表头单元格）
            builder.append("<table class=\"min-w-full divide-y divide-neutral-200 table-shadow\">");
            builder.append("<thead class=\"bg-neutral-50\">");
            builder.append("<tr>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">序号</th>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">用户ID</th>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">用户名</th>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">拉黑原因</th>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-left text-xs font-medium text-neutral-500 uppercase tracking-wider\">添加时间</th>");
            builder.append("<th scope=\"col\" class=\"px-6 py-3 text-right text-xs font-medium text-neutral-500 uppercase tracking-wider\">操作</th>");
            builder.append("</tr>");
            builder.append("</thead>");
            builder.append("<tbody class=\"bg-white divide-y divide-neutral-200\">");

            // 表格内容（每行确保有6个td对应表头）
            for (int i = 0; i < blacklistList.size(); i++) {
                Blacklist item = blacklistList.get(i);
                builder.append("<tr class=\"hover:bg-neutral-50 transition-colors duration-150\">");
                builder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm font-medium text-neutral-800\">").append(startIndex + i).append("</td>");
                builder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">").append(item.getUserId()).append("</td>");
                builder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">").append(item.getUserName()).append("</td>");
                builder.append("<td class=\"px-6 py-4 text-sm text-neutral-600 max-w-[200px]\">");
                builder.append("<span class=\"truncate inline-block\" title=\"").append(item.getReason()).append("\">").append(item.getReason()).append("</span></td>");
                builder.append("<td class=\"px-6 py-4 whitespace-nowrap text-sm text-neutral-600\">");
                builder.append(item.getCreateTime() != null ? dateFormat.format(item.getCreateTime()) : "").append("</td>");
                builder.append("<td class=\"px-6 py-4 whitespace-nowrap text-right text-sm font-medium\">");
                builder.append("<button onclick=\"removeFromBlacklist(").append(item.getId()).append(")\" ");
                builder.append("class=\"text-danger hover:text-danger/80 transition-colors duration-200\">");
                builder.append("<i class=\"fa fa-trash-alt mr-1\"></i>移除");
                builder.append("</button>");
                builder.append("</td>");
                builder.append("</tr>");
            }

            builder.append("</tbody>");
            builder.append("</table>");

            // 分页导航
            builder.append("<div class=\"mt-6 flex items-center justify-between border-t border-neutral-200 px-6 py-6\">");
            builder.append("<div class=\"text-sm text-neutral-500 mb-4 sm:mb-0\">");
            builder.append("显示第 <span class=\"font-medium text-neutral-700\">").append(pageNum).append("</span> 页，共 <span class=\"font-medium text-neutral-700\">").append(totalPages).append("</span> 页，");
            builder.append(totalCount).append(" 条记录");
            builder.append("</div>");

            builder.append("<div class=\"pagination flex items-center space-x-1\">");
            builder.append("<nav class=\"relative z-0 inline-flex rounded-md shadow-sm -space-x-px\" aria-label=\"Pagination\">");

            // 上一页按钮
            if (pageNum > 1) {
                builder.append("<a href=\"").append(buildPaginationUrl(request, pageNum - 1)).append("\" ");
                builder.append("class=\"relative inline-flex items-center px-2 py-2 rounded-l-md border border-neutral-300 bg-white text-sm font-medium text-neutral-500 hover:bg-neutral-50\">");
                builder.append("<span class=\"sr-only\">上一页</span>");
                builder.append("<i class=\"fa fa-chevron-left\"></i>");
                builder.append("</a>");
            } else {
                builder.append("<span class=\"relative inline-flex items-center px-2 py-2 rounded-l-md border border-neutral-300 bg-white text-sm font-medium text-neutral-300 cursor-not-allowed\">");
                builder.append("<span class=\"sr-only\">上一页</span>");
                builder.append("<i class=\"fa fa-chevron-left\"></i>");
                builder.append("</span>");
            }

            // 页码按钮
            int startPage = Math.max(1, pageNum - 2);
            int endPage = Math.min(totalPages, startPage + 4);
            for (int i = startPage; i <= endPage; i++) {
                if (i == pageNum) {
                    builder.append("<span class=\"z-10 bg-primary text-white relative inline-flex items-center px-4 py-2 border border-primary text-sm font-medium\">");
                    builder.append(i).append("</span>");
                } else {
                    builder.append("<a href=\"").append(buildPaginationUrl(request, i)).append("\" ");
                    builder.append("class=\"bg-white border-neutral-300 text-neutral-500 hover:bg-neutral-50 relative inline-flex items-center px-4 py-2 border text-sm font-medium\">");
                    builder.append(i).append("</a>");
                }
            }

            // 下一页按钮
            if (pageNum < totalPages) {
                builder.append("<a href=\"").append(buildPaginationUrl(request, pageNum + 1)).append("\" ");
                builder.append("class=\"relative inline-flex items-center px-2 py-2 rounded-r-md border border-neutral-300 bg-white text-sm font-medium text-neutral-500 hover:bg-neutral-50\">");
                builder.append("<span class=\"sr-only\">下一页</span>");
                builder.append("<i class=\"fa fa-chevron-right\"></i>");
                builder.append("</a>");
            } else {
                builder.append("<span class=\"relative inline-flex items-center px-2 py-2 rounded-r-md border border-neutral-300 bg-white text-sm font-medium text-neutral-300 cursor-not-allowed\">");
                builder.append("<span class=\"sr-only\">下一页</span>");
                builder.append("<i class=\"fa fa-chevron-right\"></i>");
                builder.append("</span>");
            }

            builder.append("</nav>");
            builder.append("</div>");
            builder.append("</div>");
        } else {
            // 空结果提示
            builder.append("<div class=\"bg-neutral-50 rounded-lg p-8 text-center\">");
            builder.append("<div class=\"text-neutral-400 mb-4\"><i class=\"fa fa-search text-4xl\"></i></div>");
            builder.append("<h3 class=\"text-lg font-medium text-neutral-900 mb-2\">没有找到符合条件的黑名单记录</h3>");
            builder.append("<p class=\"text-sm text-neutral-500 mb-4\">请尝试调整查询条件后重试</p>");
            builder.append("<button onclick=\"document.getElementById('searchForm').reset()\" class=\"inline-flex items-center px-4 py-2 border border-neutral-300 shadow-sm text-sm font-medium rounded-md text-neutral-700 bg-white hover:bg-neutral-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary\">");
            builder.append("<i class=\"fa fa-refresh mr-1\"></i>重置查询条件");
            builder.append("</button>");
            builder.append("</div>");
        }

        return builder.toString();
    }

    // 构建分页URL并保留查询参数
    private String buildPaginationUrl(HttpServletRequest request, int pageNum) {
        StringBuilder url = new StringBuilder();
        url.append(request.getContextPath()).append("/blacklistQuery.do?pageNum=").append(pageNum);

        // 添加查询参数
        appendQueryParam(url, "userId", request.getParameter("userId"));
        appendQueryParam(url, "userName", request.getParameter("userName"));
        appendQueryParam(url, "reasonKeyword", request.getParameter("reasonKeyword"));
        appendQueryParam(url, "startDate", request.getParameter("startDate"));
        appendQueryParam(url, "endDate", request.getParameter("endDate"));

        return url.toString();
    }

    // 追加查询参数
    private void appendQueryParam(StringBuilder url, String paramName, String paramValue) {
        if (paramValue != null && !paramValue.isEmpty()) {
            try {
                url.append("&").append(paramName).append("=").append(java.net.URLEncoder.encode(paramValue, "UTF-8"));
            } catch (Exception e) {
                url.append("&").append(paramName).append("=").append(paramValue);
            }
        }
    }


    // 记录日志并转发
    private void logAndForward(HttpServletRequest request, HttpServletResponse response, String errorMessage,
                               long startTime, String currentUser, String adminName, String ipAddress, String userAgent, String result)
            throws ServletException, IOException {
        request.setAttribute("message", errorMessage);
        request.getRequestDispatcher("/platform/blacklist/blacklistManage.jsp").forward(request, response);

        // 记录成功日志
        long executionTime = System.currentTimeMillis() - startTime;
        try {
            logDao.insertLog(currentUser, adminName, "SEARCH_BLACKLIST",
                    buildOperationContent(request), ipAddress, userAgent,
                    executionTime, result, null);
        } catch (DaoException e) {
            e.printStackTrace(); // 日志记录失败，打印异常
        }
    }

    // 构建操作内容
    private String buildOperationContent(HttpServletRequest request) {
        StringBuilder content = new StringBuilder("查询条件: ");
        content.append("用户ID=").append(request.getParameter("userId") != null ? request.getParameter("userId") : "");
        content.append(", 用户名=").append(request.getParameter("userName") != null ? request.getParameter("userName") : "");
        content.append(", 原因关键词=").append(request.getParameter("reasonKeyword") != null ? request.getParameter("reasonKeyword") : "");
        content.append(", 开始日期=").append(request.getParameter("startDate") != null ? request.getParameter("startDate") : "");
        content.append(", 结束日期=").append(request.getParameter("endDate") != null ? request.getParameter("endDate") : "");
        content.append(", 页码=").append(request.getParameter("pageNum") != null ? request.getParameter("pageNum") : "1");
        return content.toString();
    }
}