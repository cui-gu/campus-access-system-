<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>校园通行码预约管理系统</title>
    <!-- 引入字体图标和动画库 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        /* 全局样式 */
        body {
            min-height: 100vh;
            margin: 0;
            background: linear-gradient(135deg, #00c6a7, #0072ff);
            background-attachment: fixed;
            font-family: 'Segoe UI', sans-serif;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            color: #ffffff;
            overflow-x: hidden;
        }

        /* 主标题优化 */
        .container-title {
            font-size: 3rem;
            font-weight: 700;
            margin-bottom: 1rem; /* 减小底部间距 */
            text-align: center;
            color: #ffb800;
            text-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
            line-height: 1.2;
        }

        .subtitle { /* 新增副标题样式 */
            font-size: 1.25rem;
            font-weight: 300;
            margin-bottom: 2rem;
            text-align: center;
            color: rgba(255, 255, 255, 0.9);
            width: 100%; /* 确保宽度占满父容器 */
        }

        .card-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            align-items: center;
            gap: 2rem;
            padding: 1rem;
            width: 100%;
            max-width: 1200px;
        }

        .card {
            position: relative;
            width: 100%;
            max-width: 280px;
            height: auto;
            background: rgba(255, 255, 255, 0.08);
            border-radius: 25px;
            box-shadow: 0 12px 36px rgba(0, 0, 0, 0.15);
            backdrop-filter: blur(8px);
            border: 2px solid rgba(255, 255, 255, 0.1);
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            padding: 2rem 1rem;
            transition: all 0.3s ease;
            animation: fadeInUp 1s;
        }

        /* 卡片图标优化 */
        .card-icon {
            font-size: 4rem;
            color: #ffd700;
            margin-bottom: 1rem;
            text-shadow: 0 0 10px rgba(255, 215, 0, 0.6);
        }

        .card-title {
            font-size: 1.5rem;
            font-weight: 700;
            color: #ffffff;
            margin: 1rem 0;
            text-align: center;
            line-height: 1.3;
        }

        .card-text {
            font-size: 1rem;
            color: rgba(255, 255, 255, 0.8);
            margin-bottom: 1.5rem;
            text-align: center;
            padding: 0 1rem;
        }

        .btn-custom {
            width: 140px;
            height: 48px;
            font-size: 1rem;
            font-weight: 600;
            border: none;
            border-radius: 30px;
            background: linear-gradient(45deg, #ff9800, #ffd700);
            color: #212529;
            box-shadow: 0 6px 18px rgba(255, 152, 0, 0.3);
            transition: all 0.3s ease;
            display: flex; /* 使用flex布局实现垂直居中 */
            justify-content: center;
            align-items: center;
        }

        .btn-custom:hover {
            background: linear-gradient(45deg, #ffd700, #ff9800);
            box-shadow: 0 8px 28px rgba(255, 152, 0, 0.5);
            transform: translateY(-3px);
        }

        /* 动画定义 */
        @keyframes glow {
            from {
                text-shadow:
                        0 0 5px #ffd700,
                        0 0 15px #ffd700,
                        0 0 30px rgba(255, 215, 0, 0.5);
            }
            to {
                text-shadow:
                        0 0 8px #ffd700,
                        0 0 25px #ffeb3b,
                        0 0 40px rgba(255, 235, 59, 0.3);
            }
        }

        @keyframes fadeInUp {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        /* 移动端适配 */
        @media (max-width: 576px) {
            .container-title { font-size: 2rem; }
            .subtitle { font-size: 1rem; } /* 移动端副标题字体减小 */
            .card { max-width: 240px; padding: 1.5rem 0.8rem; }
            .card-icon { font-size: 3rem; }
            .card-title { font-size: 1.2rem; }
        }
    </style>
</head>
<body>
<!-- 使用专门的标题容器 -->
<div class="text-center mb-6 animate__animated animate__fadeIn">
    <h1 class="container-title">校园通行码预约管理系统</h1>
    <p class="subtitle">智慧通行，安全守护</p> <!-- 使用新的subtitle类 -->
</div>

<div class="card-container">
    <!-- 访客卡片 -->
    <div class="card animate__animated animate__fadeInLeft" data-wow-delay="0.2s">
        <i class="fas fa-user-circle card-icon"></i>
        <h5 class="card-title">访客预约</h5>
        <p class="card-text">校外人员入校通行码申请</p>
        <a href="${pageContext.request.contextPath}/user/index.jsp"
           class="btn btn-custom animate__animated animate__bounceIn">立即申请</a>
    </div>

    <!-- 管理员卡片 -->
    <div class="card animate__animated animate__fadeInRight" data-wow-delay="0.2s">
        <i class="fas fa-user-shield card-icon"></i>
        <h5 class="card-title">管理员入口</h5>
        <p class="card-text">后台管理与数据统计</p>
        <a href="${pageContext.request.contextPath}/platform/login.jsp"
           class="btn btn-custom animate__animated animate__bounceIn">进入管理</a>
    </div>
</div>

<!-- 动画库 -->
<script src="https://cdnjs.cloudflare.com/ajax/libs/wow/1.1.2/wow.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        new WOW().init();
    });
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>