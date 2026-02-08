package com.platform.controller.util;

import java.util.Map;

public class PageUtil {

    public static String generatePaginationHtml(String baseUrl, int currentPage, int pageSize, int totalCount, Map<String, Object> conditions) {
        StringBuilder html = new StringBuilder();
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // 添加查询条件到URL
        StringBuilder queryString = new StringBuilder();
        if (conditions != null) {
            for (Map.Entry<String, Object> entry : conditions.entrySet()) {
                if (entry.getValue() != null && !"".equals(entry.getValue())) {
                    queryString.append("&").append(entry.getKey()).append("=").append(entry.getValue());
                }
            }
        }

        html.append("<div class=\"pagination flex justify-center items-center mt-6\">");

        // 首页和上一页
        if (currentPage > 1) {
            html.append("<a href=\"").append(baseUrl).append("?page=1").append(queryString).append("\" class=\"px-3 py-1 border rounded-l-lg hover:bg-gray-100\">首页</a>");
            html.append("<a href=\"").append(baseUrl).append("?page=").append(currentPage - 1).append(queryString).append("\" class=\"px-3 py-1 border-r hover:bg-gray-100\">上一页</a>");
        } else {
            html.append("<span class=\"px-3 py-1 border rounded-l-lg bg-gray-100 text-gray-400\">首页</span>");
            html.append("<span class=\"px-3 py-1 border-r bg-gray-100 text-gray-400\">上一页</span>");
        }

        // 页码
        int startPage = Math.max(1, currentPage - 2);
        int endPage = Math.min(totalPages, startPage + 4);

        if (startPage > 1) {
            html.append("<a href=\"").append(baseUrl).append("?page=1").append(queryString).append("\" class=\"px-3 py-1 border-r hover:bg-gray-100\">1</a>");
            if (startPage > 2) {
                html.append("<span class=\"px-3 py-1 border-r\">...</span>");
            }
        }

        for (int i = startPage; i <= endPage; i++) {
            if (i == currentPage) {
                html.append("<span class=\"px-3 py-1 border-r bg-blue-500 text-white\">").append(i).append("</span>");
            } else {
                html.append("<a href=\"").append(baseUrl).append("?page=").append(i).append(queryString).append("\" class=\"px-3 py-1 border-r hover:bg-gray-100\">").append(i).append("</a>");
            }
        }

        if (endPage < totalPages) {
            if (endPage < totalPages - 1) {
                html.append("<span class=\"px-3 py-1 border-r\">...</span>");
            }
            html.append("<a href=\"").append(baseUrl).append("?page=").append(totalPages).append(queryString).append("\" class=\"px-3 py-1 border-r hover:bg-gray-100\">").append(totalPages).append("</a>");
        }

        // 下一页和末页
        if (currentPage < totalPages) {
            html.append("<a href=\"").append(baseUrl).append("?page=").append(currentPage + 1).append(queryString).append("\" class=\"px-3 py-1 border-r hover:bg-gray-100\">下一页</a>");
            html.append("<a href=\"").append(baseUrl).append("?page=").append(totalPages).append(queryString).append("\" class=\"px-3 py-1 border rounded-r-lg hover:bg-gray-100\">末页</a>");
        } else {
            html.append("<span class=\"px-3 py-1 border-r bg-gray-100 text-gray-400\">下一页</span>");
            html.append("<span class=\"px-3 py-1 border rounded-r-lg bg-gray-100 text-gray-400\">末页</span>");
        }

        // 显示总记录数和当前页
        html.append("<span class=\"ml-4 text-gray-600\">共 ").append(totalCount).append(" 条记录</span>");

        html.append("</div>");

        return html.toString();
    }
}