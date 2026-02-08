package com.platform.controller.util;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(filterName = "SessionTimeoutFilter", urlPatterns = "/platform/*")
public class SessionTimeoutFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 初始化方法，可留空
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        // 检查是否是登录请求，如果是则放行
        if (httpRequest.getRequestURI().endsWith("/login.do") || httpRequest.getRequestURI().endsWith("/logout.do")) {
            chain.doFilter(request, response);
            return;
        }

        // 检查会话是否为空或者是否超时
        if (session == null || session.getAttribute("admin") == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/platform/login.jsp");
            return;
        }

        // 放行请求
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // 销毁方法，可留空
    }
}