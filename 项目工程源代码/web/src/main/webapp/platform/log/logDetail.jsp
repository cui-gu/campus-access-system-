<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>日志详情</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; }
        .container { max-width: 800px; margin: 0 auto; }
        .log-detail { background-color: #f9f9f9; border: 1px solid #ddd; padding: 20px; border-radius: 5px; }
        .log-detail h3 { margin-top: 0; }
        .detail-item { margin-bottom: 15px; }
        .detail-item label { display: inline-block; width: 120px; font-weight: bold; }
        .back-btn { display: inline-block; padding: 5px 15px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 3px; }
        .back-btn:hover { background-color: #45a049; }
        .error-message { color: red; }
        .success-message { color: green; }
    </style>
</head>
<body>
<div class="container">
    <h2>日志详情</h2>

    <a href="javascript:history.back()" class="back-btn">返回</a>

    <div class="log-detail">
        <div class="detail-item">
            <label>日志ID:</label>
            <span>${viewModel.log.id}</span>
        </div>

        <div class="detail-item">
            <label>用户ID:</label>
            <span>${viewModel.log.userId}</span>
        </div>

        <div class="detail-item">
            <label>用户名:</label>
            <span>${viewModel.log.username}</span>
        </div>

        <div class="detail-item">
            <label>操作类型:</label>
            <span>${viewModel.log.operationType}</span>
        </div>

        <div class="detail-item">
            <label>操作时间:</label>
            <span>${viewModel.log.operationTime}</span>
        </div>

        <div class="detail-item">
            <label>执行时间:</label>
            <span>${viewModel.log.executionTime} 毫秒</span>
        </div>

        <div class="detail-item">
            <label>操作结果:</label>
            <span class="${viewModel.log.result == 'SUCCESS' ? 'success-message' : 'error-message'}">
                ${viewModel.log.result == 'SUCCESS' ? '成功' : '失败'}
            </span>
        </div>

        <div class="detail-item">
            <label>IP地址:</label>
            <span>${viewModel.log.ipAddress}</span>
        </div>

        <div class="detail-item">
            <label>用户代理:</label>
            <span>${viewModel.log.userAgent}</span>
        </div>

        <div class="detail-item">
            <label>操作内容:</label>
            <div style="white-space: pre-wrap; margin-left: 120px;">${viewModel.log.operationContent}</div>
        </div>

        ${viewModel.log.errorMessage != null && !viewModel.log.errorMessage.isEmpty() ?
                '<div class="detail-item">' +
                        '<label>错误信息:</label>' +
                        '<div style="white-space: pre-wrap; margin-left: 120px; color: red;">' +
                        viewModel.log.errorMessage +
                        '</div>' +
                        '</div>' : ''}
    </div>
</div>
</body>
</html>