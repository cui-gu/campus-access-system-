package com.platform.controller.audit;

import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.model.OperationLog;
import com.platform.model.LogManagementViewModel;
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

@WebServlet("/logManagement.do")
public class LogManagementServlet extends HttpServlet {
    private OperationLogDao logDao = new OperationLogDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        LogManagementViewModel viewModel = new LogManagementViewModel();

        // 获取查询参数
        String userId = request.getParameter("userId");
        String username = request.getParameter("username");
        String operationType = request.getParameter("operationType");
        String startTimeStr = request.getParameter("startTime");
        String endTimeStr = request.getParameter("endTime");
        String result = request.getParameter("result");

        // 检查是否有成功消息
        String successMessage = request.getParameter("successMessage");
        if (successMessage != null && !successMessage.isEmpty()) {
            viewModel.setErrorMessage("成功: " + successMessage);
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

        // 处理日期转换
        Date startTime = null;
        Date endTime = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        try {
            if (startTimeStr != null && !startTimeStr.isEmpty()) {
                startTime = sdf.parse(startTimeStr);
            }
            if (endTimeStr != null && !endTimeStr.isEmpty()) {
                endTime = sdf.parse(endTimeStr);
            }
        } catch (ParseException e) {
            viewModel.setErrorMessage("日期格式错误，请使用YYYY-MM-DD HH:MM:SS格式");
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
            return;
        }

        // 调用DAO执行查询
        List<OperationLog> logList = null;
        int totalCount = 0;

        try {
            logList = logDao.searchOperationLogs(
                    userId, username, operationType, startTime, endTime, result, pageNum, pageSize);

            totalCount = logDao.getTotalCount(
                    userId, username, operationType, startTime, endTime, result);
        } catch (DaoException e) {
            e.printStackTrace();
            viewModel.setErrorMessage("查询日志失败，请稍后再试");
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
            return;
        }

        // 计算分页信息
        int totalPages = (totalCount + pageSize - 1) / pageSize;
        int startPage = Math.max(1, pageNum - 2);
        int endPage = Math.min(totalPages, startPage + 4);

        // 构建日志表格HTML
        StringBuilder logTableHtml = new StringBuilder();
        if (logList == null || logList.isEmpty()) {
            logTableHtml.append("<tr><td colspan=\"8\" style=\"text-align: center; color: #999;\">没有找到符合条件的日志记录</td></tr>");
        } else {
            for (OperationLog log : logList) {
                logTableHtml.append("<tr>");
                logTableHtml.append("<td>").append(log.getId()).append("</td>");
                logTableHtml.append("<td>").append(log.getUserId()).append("</td>");
                logTableHtml.append("<td>").append(log.getUsername()).append("</td>");
                logTableHtml.append("<td>").append(log.getOperationType()).append("</td>");
                logTableHtml.append("<td>").append(log.getOperationTime()).append("</td>");
                logTableHtml.append("<td>").append(log.getExecutionTime()).append("</td>");
                logTableHtml.append("<td>");
                if ("SUCCESS".equals(log.getResult())) {
                    logTableHtml.append("<span style=\"color: green;\">成功</span>");
                } else {
                    logTableHtml.append("<span style=\"color: red;\">失败</span>");
                }
                logTableHtml.append("</td>");
                logTableHtml.append("<td><a href=\"").append(request.getContextPath())
                        .append("/logDetail.do?logId=").append(log.getId()).append("\">查看详情</a></td>");
                logTableHtml.append("</tr>");
            }
        }

        // 构建分页导航HTML
        StringBuilder paginationHtml = new StringBuilder();

        // 上一页
        if (pageNum > 1) {
            paginationHtml.append("<a href=\"").append(request.getContextPath())
                    .append("/logManagement.do?pageNum=").append(pageNum - 1)
                    .append("&userId=").append(userId)
                    .append("&username=").append(username)
                    .append("&operationType=").append(operationType)
                    .append("&startTime=").append(startTimeStr)
                    .append("&endTime=").append(endTimeStr)
                    .append("&result=").append(result)
                    .append("\">上一页</a>");
        }

        // 页码
        for (int i = startPage; i <= endPage; i++) {
            if (i == pageNum) {
                paginationHtml.append("<span class=\"current\">").append(i).append("</span>");
            } else {
                paginationHtml.append("<a href=\"").append(request.getContextPath())
                        .append("/logManagement.do?pageNum=").append(i)
                        .append("&userId=").append(userId)
                        .append("&username=").append(username)
                        .append("&operationType=").append(operationType)
                        .append("&startTime=").append(startTimeStr)
                        .append("&endTime=").append(endTimeStr)
                        .append("&result=").append(result)
                        .append("\">").append(i).append("</a>");
            }
        }

        // 下一页
        if (pageNum < totalPages) {
            paginationHtml.append("<a href=\"").append(request.getContextPath())
                    .append("/logManagement.do?pageNum=").append(pageNum + 1)
                    .append("&userId=").append(userId)
                    .append("&username=").append(username)
                    .append("&operationType=").append(operationType)
                    .append("&startTime=").append(startTimeStr)
                    .append("&endTime=").append(endTimeStr)
                    .append("&result=").append(result)
                    .append("\">下一页</a>");
        }

        paginationHtml.append("<span>共 ").append(totalCount).append(" 条记录</span>");

        // 填充视图模型
        viewModel.setLogList(logList);
        viewModel.setTotalCount(totalCount);
        viewModel.setPageNum(pageNum);
        viewModel.setPageSize(pageSize);
        viewModel.setTotalPages(totalPages);
        viewModel.setStartPage(startPage);
        viewModel.setEndPage(endPage);
        viewModel.setUserId(userId);
        viewModel.setUsername(username);
        viewModel.setOperationType(operationType);
        viewModel.setStartTime(startTimeStr);
        viewModel.setEndTime(endTimeStr);
        viewModel.setResult(result);

        // 添加构建的HTML到视图模型
        viewModel.setLogTableHtml(logTableHtml.toString());
        viewModel.setPaginationHtml(paginationHtml.toString());

        // 将视图模型存入request
        request.setAttribute("viewModel", viewModel);

        // 转发到JSP页面
        request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
    }
}