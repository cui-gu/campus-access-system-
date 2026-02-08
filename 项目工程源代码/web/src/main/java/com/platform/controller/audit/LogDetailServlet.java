package com.platform.controller.audit;

import com.platform.Dao.DaoException;
import com.platform.Dao.OperationLogDao;
import com.platform.model.OperationLog;
import com.platform.model.LogDetailViewModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/logDetail.do")
public class LogDetailServlet extends HttpServlet {
    private OperationLogDao logDao = new OperationLogDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        LogDetailViewModel viewModel = new LogDetailViewModel();

        // 获取日志ID
        String logId = request.getParameter("logId");

        if (logId == null || logId.isEmpty()) {
            viewModel.setError("日志ID不能为空");
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
            return;
        }

        try {
            // 查询日志详情
            OperationLog log = logDao.getOperationLogById(Long.parseLong(logId));

            if (log == null) {
                viewModel.setError("未找到指定日志记录");
                request.setAttribute("viewModel", viewModel);
                request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
                return;
            }

            // 填充视图模型
            viewModel.setLog(log);

            // 将视图模型存入request
            request.setAttribute("viewModel", viewModel);

            // 转发到详情页面
            request.getRequestDispatcher("/platform/log/logDetail.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            viewModel.setError("日志ID格式错误");
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
        } catch (DaoException e) {
            e.printStackTrace();
            viewModel.setError("查询日志详情失败，请稍后再试");
            request.setAttribute("viewModel", viewModel);
            request.getRequestDispatcher("/platform/log/logManagement.jsp").forward(request, response);
        }
    }
}