<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>校园通行码预约系统</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        :root {
            --primary-color: #165DFF;
            --secondary-color: #0FC6C2;
            --accent-color: #FF7D00;
            --light-bg: #F5F7FA;
            --dark-text: #1D2129;
        }

        body {
            background-color: var(--light-bg);
            font-family: 'Inter', system-ui, sans-serif;
            color: var(--dark-text);
        }

        .main-container {
            max-width: 1000px;
            margin: 50px auto;
            padding: 40px 30px;
            background-color: white;
            border-radius: 16px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.05);
        }

        .navbar {
            background-color: white;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
            padding: 16px 0;
        }

        .navbar-brand {
            color: var(--primary-color);
            font-weight: 600;
            font-size: 1.3rem;
            display: flex;
            align-items: center;
        }

        .navbar-brand i {
            margin-right: 8px;
            color: var(--accent-color);
        }

        .nav-link {
            color: #555;
            font-weight: 500;
            padding: 8px 16px !important;
            border-radius: 8px;
            transition: all 0.3s;
        }

        .nav-link:hover, .nav-link.active {
            color: var(--primary-color);
            background-color: rgba(22, 93, 255, 0.05);
        }

        .page-title {
            color: var(--primary-color);
            font-weight: 600;
            margin-bottom: 40px;
            position: relative;
            padding-bottom: 15px;
        }

        .page-title::after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 50%;
            transform: translateX(-50%);
            width: 80px;
            height: 3px;
            background-color: var(--accent-color);
            border-radius: 3px;
        }

        .service-card {
            border: none;
            border-radius: 16px;
            padding: 30px 20px;
            text-align: center;
            transition: all 0.3s;
            background-color: white;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
            height: 100%;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .service-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 25px rgba(22, 93, 255, 0.1);
        }

        .service-icon {
            font-size: 48px;
            color: var(--primary-color);
            margin-bottom: 20px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            width: 80px;
            height: 80px;
            background-color: rgba(22, 93, 255, 0.08);
            border-radius: 50%;
            transition: all 0.3s;
        }

        .service-card:hover .service-icon {
            background-color: rgba(22, 93, 255, 0.15);
            color: var(--accent-color);
        }

        .service-title {
            font-size: 1.25rem;
            font-weight: 600;
            color: var(--dark-text);
            margin-bottom: 10px;
        }

        .service-desc {
            color: #666;
            margin-bottom: 20px;
            flex-grow: 1;
        }

        .service-btn {
            background-color: var(--primary-color);
            border: none;
            padding: 12px 24px;
            border-radius: 8px;
            font-weight: 500;
            transition: all 0.3s;
            box-shadow: 0 4px 12px rgba(22, 93, 255, 0.2);
        }

        .service-btn:hover {
            background-color: #0E42D2;
            box-shadow: 0 6px 15px rgba(22, 93, 255, 0.3);
        }

        .footer {
            margin-top: 60px;
            text-align: center;
            color: #999;
            font-size: 0.9rem;
        }

        .footer a {
            color: var(--primary-color);
            text-decoration: none;
        }

        .footer a:hover {
            text-decoration: underline;
        }

        @media (max-width: 768px) {
            .main-container {
                margin: 20px;
                padding: 30px 15px;
            }

            .service-card {
                margin-bottom: 20px;
            }
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg">
    <div class="container">
        <a class="navbar-brand" href="#">
            <i class="bi bi-shield-check"></i>
            校园通行预约系统
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="index.jsp">首页</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="social_appointment.jsp">社会预约</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/officialAppointment.do">公务预约</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/user/social_appointment_search.jsp">预约查询</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">退出</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="main-container">
    <h2 class="page-title text-center">欢迎使用校园通行码预约系统</h2>

    <div class="row g-4">
        <div class="col-md-6">
            <div class="service-card">
                <div class="service-icon">
                    <i class="bi bi-person-fill"></i>
                </div>
                <h4 class="service-title mt-3">社会公众预约</h4>
                <p class="service-desc">社会公众预约通道，提供临时入校通行服务</p>
                <a href="social_appointment.jsp" class="service-btn btn btn-primary mt-3">
                    <i class="bi bi-arrow-right-circle me-2"></i>立即预约
                </a>
            </div>
        </div>

        <div class="col-md-6">
            <div class="service-card">
                <div class="service-icon">
                    <i class="bi bi-briefcase-fill"></i>
                </div>
                <h4 class="service-title mt-3">公务来访预约</h4>
                <p class="service-desc">公务访问接待预约通道，为商务活动提供便利</p>
                <a href="${pageContext.request.contextPath}/officialAppointment.do" class="service-btn btn btn-primary mt-3">
                    <i class="bi bi-arrow-right-circle me-2"></i>立即预约
                </a>
            </div>
        </div>

        <div class="col-md-6">
            <div class="service-card">
                <div class="service-icon">
                    <i class="bi bi-search-heart"></i>
                </div>
                <h4 class="service-title mt-3">社会预约查询</h4>
                <p class="service-desc">查询社会公众预约结果，查看预约详情</p>
                <a href="social_appointment_search.jsp" class="service-btn btn btn-primary mt-3">
                    <i class="bi bi-arrow-right-circle me-2"></i>立即查询
                </a>
            </div>
        </div>

        <div class="col-md-6">
            <div class="service-card">
                <div class="service-icon">
                    <i class="bi bi-search"></i>
                </div>
                <h4 class="service-title mt-3">公务预约查询</h4>
                <p class="service-desc">查询公务访问接待预约结果，获取通行凭证</p>
                <a href="official_appointment_search.jsp" class="service-btn btn btn-primary mt-3">
                    <i class="bi bi-arrow-right-circle me-2"></i>立即查询
                </a>
            </div>
        </div>
    </div>

    <div class="footer">
        <p>© 2023 校园通行预约系统 | 技术支持：<a href="mailto:support@example.com">support@example.com</a></p>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
