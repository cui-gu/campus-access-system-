<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <!-- 头部代码保持不变 -->
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>黑名单管理系统</title>
    <!-- 引入现代前端资源 -->
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <!-- Tailwind 配置 -->
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#3B82F6',       // 主色调：蓝色
                        secondary: '#10B981',     // 辅助色：绿色
                        danger: '#EF4444',        // 危险色：红色
                        warning: '#F59E0B',       // 警告色：橙色
                        dark: '#1F2937',          // 深色
                        light: '#F3F4F6',         // 浅色
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
                    boxShadow: {
                        'card': '0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05)',
                        'card-hover': '0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04)',
                    }
                }
            }
        }
    </script>

    <!-- 自定义工具类 -->
    <style type="text/tailwindcss">
        @layer utilities {
            .content-auto {
                content-visibility: auto;
            }
            .feature-card {
                @apply bg-white rounded-2xl shadow-card p-8 transition-all duration-300 hover:shadow-card-hover hover:-translate-y-1 cursor-pointer;
            }
            .icon-container {
                @apply w-16 h-16 rounded-full flex items-center justify-center mb-4;
            }
        }
    </style>

    <style>
        /* 基础动画 */
        .fade-in {
            animation: fadeIn 0.5s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        /* 平滑滚动 */
        html {
            scroll-behavior: smooth;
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
        <div class="flex items-center space-x-4">
            <!-- 新增首页链接 -->
            <a href="${pageContext.request.contextPath}/platform/index.jsp" class="text-neutral-600 hover:text-primary transition-colors">
                <i class="fa fa-home mr-1"></i>首页
            </a>
            <span class="text-gray-600 text-sm">管理员: ${sessionScope.adminName}</span>
        </div>
    </div>
</header>

<main class="flex-1 container mx-auto px-4 py-8 fade-in">
    <div class="max-w-4xl mx-auto text-center mb-12">
        <h1 class="text-[clamp(1.8rem,3vw,2.5rem)] font-bold text-dark mb-4">黑名单管理系统</h1>
        <p class="text-gray-600 text-lg">高效管理受限用户，保障系统安全与秩序</p>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-2 gap-8 max-w-4xl mx-auto">
        <!-- 查询黑名单卡片 -->
        <a href="${pageContext.request.contextPath}/platform/blacklist/blacklistManage.jsp" class="feature-card">
            <div class="icon-container bg-blue-100">
                <i class="fa fa-search text-blue-500 text-2xl"></i>
            </div>
            <h2 class="text-xl font-bold text-dark mb-2">查询黑名单</h2>
            <p class="text-gray-600 mb-4">根据多种条件搜索和查看黑名单用户，支持分页浏览和快速筛选。</p>
            <div class="mt-4">
                    <span class="inline-block px-3 py-1 bg-blue-50 text-blue-600 rounded-full text-sm font-medium">
                        搜索 · 筛选 · 管理
                    </span>
            </div>
        </a>

        <!-- 添加黑名单卡片 -->
        <a href="${pageContext.request.contextPath}/platform/blacklist/blacklistAdd.jsp" class="feature-card">
            <div class="icon-container bg-red-100">
                <i class="fa fa-user-times text-red-500 text-2xl"></i>
            </div>
            <h2 class="text-xl font-bold text-dark mb-2">添加黑名单</h2>
            <p class="text-gray-600 mb-4">快速将违规用户添加到黑名单，设置原因并自动记录操作时间。</p>
            <div class="mt-4">
                    <span class="inline-block px-3 py-1 bg-red-50 text-red-600 rounded-full text-sm font-medium">
                        限制 · 封禁 · 记录
                    </span>
            </div>
        </a>
    </div>

    <!-- 系统统计卡片 -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-6 max-w-4xl mx-auto mt-12">
        <!-- 当前黑名单总数卡片 -->
        <div class="bg-white rounded-xl shadow-md p-6">
            <div class="flex items-center justify-between">
                <h3 class="text-gray-500 font-medium">当前黑名单总数</h3>
                <i class="fa fa-list-alt text-primary text-xl"></i>
            </div>
            <div class="mt-2">
                <p class="text-3xl font-bold text-dark">${totalCount}</p>
            </div>
            <div class="mt-4 text-sm ${countIncrease >= 0 ? 'text-green-600' : 'text-red-600'} flex items-center">
                <i class="fa fa-${countIncrease >= 0 ? 'arrow-up' : 'arrow-down'} mr-1"></i>
                <span>较昨日 ${countIncrease >= 0 ? '增加' : '减少'} ${Math.abs(countIncrease)}</span>
            </div>
        </div>

        <!-- 今日新增卡片 -->
        <div class="bg-white rounded-xl shadow-md p-6">
            <div class="flex items-center justify-between">
                <h3 class="text-gray-500 font-medium">今日新增</h3>
                <i class="fa fa-calendar-plus-o text-warning text-xl"></i>
            </div>
            <div class="mt-2">
                <p class="text-3xl font-bold text-dark">${todayCount}</p>
            </div>
            <div class="mt-4 text-sm text-green-600 flex items-center">
                <i class="fa fa-check-circle mr-1"></i>
                <span>已处理所有新增</span>
            </div>
        </div>

        <!-- 主要拉黑原因卡片 -->
        <div class="bg-white rounded-xl shadow-md p-6">
            <div class="flex items-center justify-between">
                <h3 class="text-gray-500 font-medium">主要拉黑原因</h3>
                <i class="fa fa-exclamation-triangle text-danger text-xl"></i>
            </div>
            <div class="mt-2">
                <p class="text-lg font-bold text-dark">${topReason}</p>
            </div>
            <div class="mt-4 text-sm text-gray-600">
                <span>占比 ${topReasonPercent}%</span>
            </div>
        </div>
    </div>
</main>

<footer class="bg-white border-t border-gray-200 py-4 mt-8">
    <div class="container mx-auto px-4 text-center text-gray-500 text-sm">
        <p>© ${year} 校园通行码管理系统 - 黑名单管理模块</p>
    </div>
</footer>

<script>
    // 页面加载完成后执行
    document.addEventListener('DOMContentLoaded', function() {
        // 为卡片添加点击反馈
        const cards = document.querySelectorAll('.feature-card');
        cards.forEach(card => {
            card.addEventListener('click', function() {
                this.classList.add('scale-95');
                setTimeout(() => {
                    this.classList.remove('scale-95');
                }, 150);
            });
        });
    });
</script>
</body>
</html>