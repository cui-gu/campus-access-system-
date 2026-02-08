<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>添加成功 - 黑名单管理系统</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <!-- Tailwind 配置 -->
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#3B82F6',
                        secondary: '#10B981',
                        danger: '#EF4444',
                        dark: '#1F2937',
                        light: '#F3F4F6',
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
                }
            }
        }
    </script>

    <style>
        /* 基础动画 */
        .fade-in {
            animation: fadeIn 0.5s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .success-icon {
            animation: scaleIn 0.6s ease-out;
        }

        @keyframes scaleIn {
            0% { transform: scale(0); }
            70% { transform: scale(1.2); }
            100% { transform: scale(1); }
        }
    </style>
</head>
<body class="font-inter bg-gray-50 min-h-screen flex flex-col">
<!-- 顶部导航 -->
<header class="bg-white shadow-sm sticky top-0 z-10">
    <div class="container mx-auto px-4 py-3 flex justify-between items-center">
        <div class="flex items-center space-x-2">
            <i class="fa fa-shield text-primary text-xl"></i>
            <h1 class="text-lg font-bold text-dark">校园通行码系统</h1>
        </div>
        <div>
            <a href="${pageContext.request.contextPath}/logout.do" class="text-gray-600 hover:text-primary transition-colors duration-200 flex items-center">
                <i class="fa fa-sign-out mr-1"></i>退出
            </a>
        </div>
    </div>
</header>

<main class="flex-1 container mx-auto px-4 py-12 fade-in">
    <div class="max-w-2xl mx-auto text-center">
        <div class="w-20 h-20 bg-green-100 rounded-full flex items-center justify-center mx-auto mb-6 success-icon">
            <i class="fa fa-check text-green-500 text-3xl"></i>
        </div>

        <h1 class="text-[clamp(1.8rem,3vw,2.5rem)] font-bold text-dark mb-3">添加成功</h1>
        <p class="text-gray-600 text-lg mb-8">用户已成功加入黑名单</p>

        <div class="bg-white rounded-xl shadow-md p-6 mb-8 text-left">
            <h3 class="text-lg font-semibold text-dark mb-4">黑名单信息</h3>
            <div class="space-y-3">
                <div class="flex justify-between">
                    <span class="text-gray-600">用户ID:</span>
                    <span class="font-medium"><%= request.getAttribute("userId") %></span>
                </div>
                <div class="flex justify-between">
                    <span class="text-gray-600">用户名:</span>
                    <span class="font-medium"><%= request.getAttribute("userName") %></span>
                </div>
                <div class="flex justify-between">
                    <span class="text-gray-600">添加时间:</span>
                    <span class="font-medium"><%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()) %></span>
                </div>
            </div>
        </div>

        <div class="flex flex-col sm:flex-row justify-center gap-4">
            <a href="${pageContext.request.contextPath}/platform/blacklist/blacklistAdd.jsp" class="bg-primary hover:bg-primary/90 text-white font-medium py-2.5 px-6 rounded-lg shadow-md transition-all duration-300 flex items-center justify-center">
                <i class="fa fa-plus mr-2"></i>继续添加
            </a>
            <a href="${pageContext.request.contextPath}/blacklistQuery.do" class="bg-gray-200 hover:bg-gray-300 text-gray-800 font-medium py-2.5 px-6 rounded-lg shadow-md transition-all duration-300 flex items-center justify-center">
                <i class="fa fa-list mr-2"></i>查看黑名单
            </a>
        </div>
    </div>
</main>

<footer class="bg-white border-t border-gray-200 py-4 mt-8">
    <div class="container mx-auto px-4 text-center text-gray-500 text-sm">
        <p>© ${year} 校园通行码管理系统 - 黑名单管理模块</p>
    </div>
</footer>
</body>
</html>