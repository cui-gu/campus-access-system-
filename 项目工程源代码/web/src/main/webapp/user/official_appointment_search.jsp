<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>社会预约查询</title>
    <link href="${pageContext.request.contextPath}/user/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <style>
        :root {
            --primary-color: #007bff;
            --secondary-color: #6c757d;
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

        .search-container {
            background-color: white;
            border-radius: 20px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
            padding: 40px 30px;
            max-width: 500px;
            width: 100%;
            animation: fadeIn 0.5s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .search-header {
            text-align: center;
            margin-bottom: 30px;
        }

        .search-icon {
            font-size: 3rem;
            color: var(--primary-color);
            margin-bottom: 15px;
            display: inline-block;
            animation: pulse 2s infinite;
        }

        @keyframes pulse {
            0% { transform: scale(1); }
            50% { transform: scale(1.05); }
            100% { transform: scale(1); }
        }

        .search-title {
            font-size: 1.8rem;
            font-weight: 600;
            color: var(--dark-color);
        }

        .search-subtitle {
            font-size: 1rem;
            color: var(--secondary-color);
            margin-top: 5px;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-label {
            font-weight: 500;
            color: var(--dark-color);
            margin-bottom: 8px;
            display: block;
        }

        .form-control {
            height: 50px;
            border-radius: 10px;
            border: 1px solid #e0e0e0;
            padding: 0 15px;
            transition: border-color var(--transition-time), box-shadow var(--transition-time);
        }

        .form-control:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.25);
            outline: none;
        }

        .form-control::placeholder {
            color: #a0a0a0;
        }

        .btn-search {
            width: 100%;
            height: 50px;
            border-radius: 10px;
            background-color: var(--primary-color);
            border: none;
            color: white;
            font-weight: 500;
            transition: all var(--transition-time);
            box-shadow: 0 4px 12px rgba(0, 123, 255, 0.2);
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .btn-search:hover {
            background-color: #0069d9;
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(0, 123, 255, 0.3);
        }

        .btn-icon {
            margin-right: 10px;
            font-size: 1.2rem;
        }

        .error-container {
            margin-top: 20px;
            padding: 15px;
            background-color: #f8d7da;
            border-radius: 10px;
            color: var(--danger-color);
            text-align: center;
            animation: shake 0.5s;
        }

        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            10%, 30%, 50%, 70%, 90% { transform: translateX(-5px); }
            20%, 40%, 60%, 80% { transform: translateX(5px); }
        }

        .footer-link {
            display: block;
            text-align: center;
            margin-top: 25px;
            color: var(--secondary-color);
            text-decoration: none;
            transition: color var(--transition-time);
        }

        .footer-link:hover {
            color: var(--primary-color);
        }

        @media (max-width: 576px) {
            .search-container {
                padding: 30px 20px;
            }

            .search-title {
                font-size: 1.5rem;
            }

            .form-control, .btn-search {
                height: 45px;
            }
        }
    </style>
</head>
<body>
<div class="search-container">
    <div class="search-header">
        <div class="search-icon">
            <i class="fa fa-search"></i>
        </div>
        <h2 class="search-title">公务预约查询</h2>
        <p class="search-subtitle">请输入以下信息查询您的预约记录</p>
    </div>

    <form action="${pageContext.request.contextPath}/searchOfficialAppointmentUser.do" method="post" id="searchForm">
        <div class="form-group">
            <label for="idCard" class="form-label">身份证号：</label>
            <input type="text" class="form-control" id="idCard" name="idCard" placeholder="请输入18位身份证号" required>
            <div class="invalid-feedback" id="idCardError">请输入有效的18位身份证号</div>
        </div>

        <div class="form-group">
            <label for="name" class="form-label">姓名：</label>
            <input type="text" class="form-control" id="name" name="name" placeholder="请输入姓名" required>
            <div class="invalid-feedback" id="nameError">请输入姓名</div>
        </div>

        <button type="submit" class="btn-search">
            <i class="fa fa-search btn-icon"></i> 立即查询
        </button>
    </form>

    <c:if test="${not empty error}">
        <div class="error-container">
                ${error}
        </div>
    </c:if>

    <a href="${pageContext.request.contextPath}/user/index.jsp" class="footer-link">
        <i class="fa fa-home mr-1"></i> 返回首页
    </a>
</div>
<script>
    document.getElementById('idCard').addEventListener('input', function() {
        const idCard = this.value.trim();
        const idCardRegex = /(^\d{18}$)|(^\d{17}(\d|X|x)$)/;

        if (idCardRegex.test(idCard)) {
            this.classList.remove('is-invalid');
        } else if (idCard !== '') {
            this.classList.add('is-invalid');
        }
    });

    document.getElementById('name').addEventListener('input', function() {
        if (this.value.trim() !== '') {
            this.classList.remove('is-invalid');
        }
    });
</script>
</body>
</html>