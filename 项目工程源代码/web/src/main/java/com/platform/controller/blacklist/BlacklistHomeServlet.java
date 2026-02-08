package com.platform.controller.blacklist;

import com.platform.Dao.BlacklistDao;
import com.platform.Dao.DaoException;
import com.platform.model.BlacklistStatistics;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/blacklistHome.do")
public class BlacklistHomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BlacklistDao blacklistDao = new BlacklistDao();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // 获取统计数据
            BlacklistStatistics stats = blacklistDao.getBlacklistStatistics();

            // 计算今日新增数量
            String today = sdf.format(new Date());
            int todayCount = blacklistDao.getBlacklistCountByDate(today);

            // 将数据存入request
            request.setAttribute("totalCount", stats.getTotalCount());
            request.setAttribute("todayCount", todayCount);
            request.setAttribute("countIncrease", stats.getTodayIncrease());
            request.setAttribute("topReason", stats.getTopReason());
            request.setAttribute("topReasonPercent", stats.getTopReasonPercent());

            // 转发到首页
            request.getRequestDispatcher("/platform/blacklist/blacklistIndex.jsp").forward(request, response);

        } catch (DaoException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "获取统计数据失败，请稍后再试");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}