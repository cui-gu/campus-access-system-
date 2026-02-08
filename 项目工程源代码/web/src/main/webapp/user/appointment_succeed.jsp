<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>预约申请 - 成功</title>
    <link href="css/bootstrap.min.css" rel="stylesheet">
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

        .success-card {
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

        .success-icon {
            font-size: 6rem;
            color: var(--success-color);
            margin-bottom: 20px;
            display: inline-block;
            animation: bounceIn 1s ease-in-out;
        }

        @keyframes bounceIn {
            0% { transform: scale(0); opacity: 0; }
            60% { transform: scale(1.2); }
            100% { transform: scale(1); opacity: 1; }
        }

        .success-title {
            font-size: 1.8rem;
            font-weight: 600;
            color: var(--dark-color);
            margin-bottom: 10px;
        }

        .success-message {
            font-size: 1.1rem;
            color: #555;
            margin-bottom: 30px;
        }

        .progress-container {
            margin-bottom: 30px;
        }

        .progress-bar-container {
            height: 8px;
            background-color: #e9ecef;
            border-radius: 4px;
            overflow: hidden;
            box-shadow: inset 0 1px 2px rgba(0, 0, 0, 0.1);
        }

        .progress-bar {
            height: 100%;
            background: linear-gradient(90deg, #28a745 0%, #28a745 100%);
            width: 0%;
            transition: width 1s ease-in-out;
            border-radius: 4px;
            position: relative;
        }

        .progress-bar::after {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(90deg, rgba(255,255,255,0) 0%, rgba(255,255,255,0.2) 50%, rgba(255,255,255,0) 100%);
            animation: shine 2s infinite;
        }

        @keyframes shine {
            0% { transform: translateX(-100%); }
            100% { transform: translateX(100%); }
        }

        .countdown {
            margin-top: 10px;
            color: #6c757d;
            font-size: 0.9rem;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .countdown-number {
            font-weight: 600;
            color: var(--success-color);
            margin: 0 5px;
            display: inline-block;
            min-width: 18px;
        }

        .btn-home {
            padding: 10px 25px;
            border-radius: 25px;
            font-weight: 500;
            transition: all var(--transition-time);
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            background-color: var(--primary-color);
            color: white;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            text-decoration: none;
        }

        .btn-home:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(0, 0, 0, 0.15);
            background-color: #0069d9;
            color: white;
        }

        .btn-icon {
            margin-right: 8px;
        }

        @media (max-width: 576px) {
            .success-card {
                padding: 30px 20px;
            }

            .success-icon {
                font-size: 5rem;
            }

            .success-title {
                font-size: 1.5rem;
            }

            .success-message {
                font-size: 1rem;
            }
        }
    </style>
</head>
<body>
<div class="success-card">
    <div class="success-icon">
        <i class="fa fa-check-circle"></i>
    </div>
    <h2 class="success-title">预约申请成功</h2>
    <p class="success-message">您的预约申请已提交，结果审核中</p>

    <div class="progress-container">
        <div class="progress-bar-container">
            <div class="progress-bar" id="progressBar"></div>
        </div>
        <div class="countdown">
            <span>将在</span>
            <span class="countdown-number" id="countdownNumber">5</span>
            <span>秒后自动返回首页</span>
        </div>
    </div>

    <a href="${pageContext.request.contextPath}/user/index.jsp" class="btn-home">
        <i class="fa fa-home btn-icon"></i> 立即返回首页
    </a>
</div>

<script>
    let seconds = 5;
    const countdownNumber = document.getElementById('countdownNumber');
    const progressBar = document.getElementById('progressBar');

    progressBar.style.width = '0%';

    setTimeout(() => {
        progressBar.style.width = '100%';
    }, 100);

    function updateCountdown() {
        seconds--;
        countdownNumber.textContent = seconds;

        if (seconds <= 0) {
            window.location.href = '${pageContext.request.contextPath}/user/index.jsp';
        } else {
            setTimeout(updateCountdown, 1000);
        }
    }

    setTimeout(updateCountdown, 1000);
</script>
</body>
</html>
