<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>预约申请 - 失败</title>
    <link href="${pageContext.request.contextPath}/user/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <style>
        :root {
            --primary-color: #007bff;
            --success-color: #28a745;
            --danger-color: #dc3545;
            --warning-color: #ffc107;
            --info-color: #17a2b8;
            --light-color: #f8f9fa;
            --dark-color: #343a40;
            --transition-time: 0.3s;
        }

        body {
            background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .error-card {
            background-color: white;
            border-radius: 20px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
            padding: 40px 30px;
            max-width: 500px;
            width: 100%;
            text-align: center;
            animation: fadeIn 0.5s ease-in-out;
            transform-origin: center;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: scale(0.95); }
            to { opacity: 1; transform: scale(1); }
        }

        .error-icon {
            font-size: 6rem;
            color: var(--danger-color);
            margin-bottom: 20px;
            display: inline-block;
            animation: pulse 2s infinite;
        }

        @keyframes pulse {
            0% { transform: scale(1); }
            50% { transform: scale(1.05); }
            100% { transform: scale(1); }
        }

        .error-title {
            font-size: 1.8rem;
            font-weight: 600;
            color: var(--dark-color);
            margin-bottom: 15px;
        }

        .error-message {
            font-size: 1.1rem;
            color: #555;
            margin-bottom: 30px;
            line-height: 1.5;
        }

        .btn-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 15px;
        }

        .btn-action {
            padding: 10px 25px;
            border-radius: 25px;
            font-weight: 500;
            transition: all var(--transition-time);
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            display: inline-flex;
            align-items: center;
            justify-content: center;
            text-decoration: none;
        }

        .btn-action:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(0, 0, 0, 0.15);
        }

        .btn-back {
            background-color: var(--primary-color);
            color: white;
        }

        .btn-back:hover {
            background-color: #0069d9;
            color: white;
        }

        .btn-home {
            background-color: #f8f9fa;
            color: var(--dark-color);
            border: 1px solid #e0e0e0;
        }

        .btn-home:hover {
            background-color: #e9ecef;
            color: var(--dark-color);
        }

        .btn-icon {
            margin-right: 8px;
        }

        /* 响应式调整 */
        @media (max-width: 576px) {
            .error-card {
                padding: 30px 20px;
            }

            .error-icon {
                font-size: 5rem;
            }

            .error-title {
                font-size: 1.5rem;
            }

            .error-message {
                font-size: 1rem;
            }

            .btn-container {
                flex-direction: column;
            }
        }
    </style>
</head>
<body>
<div class="error-card">
    <div class="error-icon">
        <i class="fa fa-times-circle"></i>
    </div>
    <h2 class="error-title">预约申请失败</h2>
    <div class="error-message">
        <c:if test="${not empty error}">
            ${error}
        </c:if>
        <c:if test="${empty error}">
            抱歉，预约申请未能成功提交，请检查填写信息并重试。
        </c:if>
    </div>
    <!-- 在index.jsp适当位置添加 -->
    <% if (session.getAttribute("errorMessage") != null) { %>
    <div class="bg-danger/10 border border-danger/30 text-danger p-4 rounded-lg mb-6">
        <i class="fa fa-exclamation-circle mr-2"></i>
        <%= session.getAttribute("errorMessage") %>
        <% session.removeAttribute("errorMessage"); %>
    </div>
    <% } %>
    <div class="btn-container">
        <a href="javascript:history.back()" class="btn-action btn-back">
            <i class="fa fa-arrow-left btn-icon"></i> 返回修改
        </a>
        <a href="${pageContext.request.contextPath}/user/index.jsp" class="btn-action btn-home">
            <i class="fa fa-home btn-icon"></i> 返回首页
        </a>
    </div>
</div>
</body>
</html>
