<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>操作日志管理</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">
    <style type="text/tailwindcss">
        @layer utilities {
            .content-auto {
                content-visibility: auto;
            }
            .btn-hover {
                @apply transition-all duration-300 hover:shadow-lg hover:-translate-y-0.5;
            }
        }
    </style>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; }
        .container { max-width: 1200px; margin: 0 auto; }
        .search-form { background-color: #f5f5f5; padding: 15px; border-radius: 5px; margin-bottom: 20px; }
        .search-form .form-group { margin-bottom: 15px; }
        .search-form label { display: inline-block; width: 100px; margin-right: 10px; }
        .search-form input, .search-form select { padding: 5px; border: 1px solid #ddd; border-radius: 3px; }
        .search-form button { padding: 5px 15px; background-color: #4CAF50; color: white; border: none; border-radius: 3px; cursor: pointer; }
        .search-form button:hover { background-color: #45a049; }
        .log-table { width: 100%; border-collapse: collapse; }
        .log-table th, .log-table td { padding: 8px; border: 1px solid #ddd; text-align: left; }
        .log-table th { background-color: #f2f2f2; }
        .pagination { margin-top: 20px; text-align: center; }
        .pagination a, .pagination span { display: inline-block; padding: 5px 10px; margin: 0 2px; border: 1px solid #ddd; }
        .pagination a { text-decoration: none; color: #0066cc; }
        .pagination a:hover { background-color: #f5f5f5; }
        .pagination .current { background-color: #4CAF50; color: white; border-color: #4CAF50; }
        .message { padding: 10px; margin-bottom: 15px; border-radius: 3px; }
        .success { background-color: #d4edda; color: #155724; }
        .error { background-color: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
<div class="container relative">
    <!-- 返回按钮 -->
    <div class="absolute top-0 right-0">
        <a href="${pageContext.request.contextPath}/platform/index.jsp" class="inline-flex items-center justify-center px-4 py-2 bg-gray-200 hover:bg-gray-300 text-gray-800 rounded-lg shadow transition-all duration-300 hover:shadow-lg hover:-translate-y-0.5">
            <i class="fa fa-arrow-left mr-2"></i>返回首页
        </a>
    </div>

    <h2 class="pt-12">操作日志管理</h2>

    <!-- 消息提示 -->
    ${viewModel.errorMessage != null ?
            '<div class="message ' +
                    (viewModel.errorMessage.startsWith("成功") ? "success" : "error") +
                    '">' + viewModel.errorMessage + '</div>' : ''}

    <!-- 查询表单 -->
    <div class="search-form">
        <form action="${pageContext.request.contextPath}/logManagement.do" method="post">
            <div class="form-group">
                <label>用户ID:</label>
                <input type="text" name="userId" value="${viewModel.userId}" placeholder="请输入用户ID">

                <label>用户名:</label>
                <input type="text" name="username" value="${viewModel.username}" placeholder="请输入用户名">

                <label>操作类型:</label>
                <select name="operationType">
                    <option value="">全部</option>
                    <option value="LOGIN" ${viewModel.operationType == 'LOGIN' ? 'selected' : ''}>登录</option>
                    <option value="VIEW_APPOINTMENT" ${viewModel.operationType == 'VIEW_APPOINTMENT' ? 'selected' : ''}>查看预约</option>
                    <option value="SEARCH_SOCIAL_APPOINTMENT" ${viewModel.operationType == 'SEARCH_SOCIAL_APPOINTMENT' ? 'selected' : ''}>搜索社会预约</option>
                    <option value="OFFICIAL_APPOINTMENT_AUDIT" ${viewModel.operationType == 'OFFICIAL_APPOINTMENT_AUDIT' ? 'selected' : ''}>审核公务预约</option>
                    <option value="SEARCH_BLACKLIST" ${viewModel.operationType == 'SEARCH_BLACKLIST' ? 'selected' : ''}>搜索黑名单</option>
                    <option value="ADD_BLACKLIST" ${viewModel.operationType == 'ADD_BLACKLIST' ? 'selected' : ''}>添加黑名单</option>
                </select>
            </div>

            <div class="form-group">
                <label>开始时间:</label>
                <input type="text" name="startTime" value="${viewModel.startTime}" placeholder="YYYY-MM-DD HH:MM:SS">

                <label>结束时间:</label>
                <input type="text" name="endTime" value="${viewModel.endTime}" placeholder="YYYY-MM-DD HH:MM:SS">

                <label>操作结果:</label>
                <select name="result">
                    <option value="">全部</option>
                    <option value="SUCCESS" ${viewModel.result == 'SUCCESS' ? 'selected' : ''}>成功</option>
                    <option value="FAIL" ${viewModel.result == 'FAIL' ? 'selected' : ''}>失败</option>
                </select>

                <button type="submit">查询</button>
                <button type="button" onclick="resetForm()">重置</button>
            </div>
        </form>
    </div>

    <!-- 日志列表 -->
    <div class="log-table-container">
        <table class="log-table">
            <thead>
            <tr>
                <th>日志ID</th>
                <th>用户ID</th>
                <th>用户名</th>
                <th>操作类型</th>
                <th>操作时间</th>
                <th>执行时间(ms)</th>
                <th>操作结果</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            ${viewModel.logTableHtml}
            </tbody>
        </table>
    </div>

    <!-- 分页导航 -->
    <div class="pagination">
        ${viewModel.paginationHtml}
    </div>
</div>

<script>
    function resetForm() {
        document.querySelector('form').reset();
    }
</script>
</body>
</html>