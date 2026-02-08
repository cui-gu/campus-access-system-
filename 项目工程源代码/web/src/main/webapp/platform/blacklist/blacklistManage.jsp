<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>黑名单查询 - 校园通行码系统</title>
    <!-- 引入Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- 引入Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css" rel="stylesheet">

    <!-- 配置Tailwind自定义颜色 -->
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        secondary: '#36D399',
                        danger: '#F87272',
                        warning: '#FBBD23',
                        info: '#3ABFF8',
                        neutral: {
                            50: '#F9FAFB',
                            100: '#F3F4F6',
                            200: '#E5E7EB',
                            300: '#D1D5DB',
                            400: '#9CA3AF',
                            500: '#6B7280',
                            600: '#4B5563',
                            700: '#374151',
                            800: '#1F2937',
                            900: '#111827',
                        }
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
                    boxShadow: {
                        'card': '0 10px 25px -5px rgba(0, 0, 0, 0.05), 0 8px 10px -6px rgba(0, 0, 0, 0.01)',
                        'card-hover': '0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04)',
                    },
                    animation: {
                        'fade-in': 'fadeIn 0.3s ease-in-out',
                        'slide-up': 'slideUp 0.3s ease-out',
                    },
                    keyframes: {
                        fadeIn: {
                            '0%': { opacity: '0', transform: 'translateY(10px)' },
                            '100%': { opacity: '1', transform: 'translateY(0)' }
                        },
                        slideUp: {
                            '0%': { transform: 'translateY(20px)', opacity: '0' },
                            '100%': { transform: 'translateY(0)', opacity: '1' }
                        }
                    }
                },
            }
        }
    </script>

    <!-- 自定义工具类 -->
    <style type="text/tailwindcss">
        @layer utilities {
            .content-auto {
                content-visibility: auto;
            }
            .card-gradient {
                @apply bg-gradient-to-br from-white to-neutral-50;
            }
            .btn-effect {
                @apply transform transition-all duration-300 hover:-translate-y-0.5 hover:shadow-lg;
            }
            .input-focus {
                @apply focus:ring-2 focus:ring-primary/30 focus:border-primary transition-all duration-200;
            }
            .table-shadow {
                box-shadow: 0 1px 3px 0 rgba(0, 0, 0, 0.05);
            }
            .badge {
                @apply px-2.5 py-0.5 rounded-full text-xs font-medium;
            }
        }
    </style>
</head>
<body class="font-inter bg-neutral-50 min-h-screen flex flex-col">
<!-- 顶部导航栏 -->
<header class="bg-white shadow-sm sticky top-0 z-50 transition-all duration-300">
    <div class="container mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center py-4">
            <div class="flex items-center gap-3">
                <i class="fa fa-ban text-primary text-2xl"></i>
                <h1 class="text-xl sm:text-2xl font-bold text-neutral-800">校园通行码系统</h1>
            </div>
            <nav>
                <ul class="flex items-center gap-6">
                    <li><a href="${pageContext.request.contextPath}/blacklistHome.do" class="text-neutral-600 hover:text-primary transition-colors duration-200 flex items-center">
                        <i class="fa fa-arrow-left mr-1"></i>黑名单首页
                    </a></li>
                </ul>
            </nav>
        </div>
    </div>
</header>

<!-- 主要内容区域 -->
<main class="flex-grow container mx-auto px-4 sm:px-6 lg:px-8 py-8">
    <!-- 页面标题 -->
    <div class="mb-8 animate-fade-in">
        <h2 class="text-[clamp(1.5rem,3vw,2.5rem)] font-bold text-neutral-800 mb-2">黑名单查询</h2>
        <p class="text-neutral-500 max-w-2xl">根据用户信息和拉黑记录快速查询黑名单，有效管理校园通行权限</p>
    </div>

    <!-- 消息提示区域 -->
    <c:if test="${not empty message}">
        <div class="mb-8 animate-slide-up">
            <div class="bg-white border-l-4 border-danger p-4 rounded-r-lg shadow-sm">
                <div class="flex">
                    <div class="flex-shrink-0">
                        <i class="fas fa-exclamation-circle text-danger"></i>
                    </div>
                    <div class="ml-3">
                        <p class="text-sm font-medium text-neutral-800">${message}</p>
                    </div>
                </div>
            </div>
        </div>
    </c:if>

    <!-- 黑名单查询卡片 -->
    <div class="bg-white rounded-2xl card-shadow card-gradient p-6 sm:p-8 mb-8 animate-slide-up" style="animation-delay: 0.1s">
        <div class="flex items-center justify-between mb-6">
            <div class="flex items-center gap-3">
                <div class="w-12 h-12 rounded-full bg-primary/10 flex items-center justify-center">
                    <i class="fa fa-search text-primary text-xl"></i>
                </div>
                <h3 class="text-xl font-semibold text-neutral-800">黑名单查询</h3>
            </div>
            <a href="${pageContext.request.contextPath}/platform/blacklist/blacklistAdd.jsp" class="bg-secondary hover:bg-secondary/90 text-white font-medium py-2.5 px-4 rounded-lg btn-effect flex items-center">
                <i class="fa fa-plus mr-2"></i>添加黑名单
            </a>
        </div>

        <form action="${pageContext.request.contextPath}/blacklistQuery.do" method="get" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6" id="searchForm">
            <!-- 用户ID -->
            <div>
                <label for="userId" class="block text-sm font-medium text-neutral-700 mb-2">
                    <i class="fa fa-user-id mr-1 text-neutral-500"></i>用户ID
                </label>
                <input type="text" id="userId" name="userId" value="${param.userId}"
                       class="w-full px-4 py-3 bg-white border border-neutral-200 rounded-lg input-focus"
                       placeholder="输入用户ID查询">
            </div>

            <!-- 用户名 -->
            <div>
                <label for="userName" class="block text-sm font-medium text-neutral-700 mb-2">
                    <i class="fa fa-user mr-1 text-neutral-500"></i>用户名
                </label>
                <input type="text" id="userName" name="userName" value="${param.userName}"
                       class="w-full px-4 py-3 bg-white border border-neutral-200 rounded-lg input-focus"
                       placeholder="输入用户名查询">
            </div>

            <!-- 起始日期 -->
            <div>
                <label for="startDate" class="block text-sm font-medium text-neutral-700 mb-2">
                    <i class="fa fa-calendar mr-1 text-neutral-500"></i>起始日期
                </label>
                <input type="date" id="startDate" name="startDate" value="${param.startDate}"
                       class="w-full px-4 py-3 bg-white border border-neutral-200 rounded-lg input-focus">
            </div>

            <!-- 结束日期 -->
            <div>
                <label for="endDate" class="block text-sm font-medium text-neutral-700 mb-2">
                    <i class="fa fa-calendar-check-o mr-1 text-neutral-500"></i>结束日期
                </label>
                <input type="date" id="endDate" name="endDate" value="${param.endDate}"
                       class="w-full px-4 py-3 bg-white border border-neutral-200 rounded-lg input-focus">
            </div>

            <!-- 原因关键词 -->
            <div class="lg:col-span-4">
                <label for="reasonKeyword" class="block text-sm font-medium text-neutral-700 mb-2">
                    <i class="fa fa-comment-dots mr-1 text-neutral-500"></i>拉黑原因关键词
                </label>
                <input type="text" id="reasonKeyword" name="reasonKeyword" value="${param.reasonKeyword}"
                       class="w-full px-4 py-3 bg-white border border-neutral-200 rounded-lg input-focus"
                       placeholder="输入拉黑原因关键词">
            </div>

            <!-- 提交按钮 -->
            <div class="lg:col-span-4 flex justify-end pt-2">
                <button type="submit"
                        class="bg-primary hover:bg-primary/90 text-white font-medium py-3 px-6 rounded-lg btn-effect flex items-center">
                    <i class="fa fa-search mr-2"></i>
                    <span>查询黑名单</span>
                </button>
            </div>
        </form>
    </div>

    <!-- 黑名单列表卡片 -->
    <div class="bg-white rounded-2xl card-shadow card-gradient mb-8 animate-slide-up" style="animation-delay: 0.2s">
        <div class="p-6 sm:p-8 border-b border-neutral-200">
            <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between">
                <h3 class="text-xl font-semibold text-neutral-800">黑名单列表</h3>
                <p class="text-sm text-neutral-500 mt-2 sm:mt-0">当前共 ${totalCount} 条黑名单记录</p>
            </div>
        </div>

        <!-- 黑名单表格 -->
        <div class="overflow-x-auto">
            ${blacklistTable}
        </div>
    </div>
</main>

<!-- 页脚 -->
<footer class="bg-white border-t border-neutral-200 py-6 mt-12">
    <div class="container mx-auto px-4 sm:px-6 lg:px-8 text-center text-neutral-500 text-sm">
        <p>© ${year} 校园通行码管理系统 | 黑名单管理模块</p>
        <p class="mt-1 text-xs text-neutral-400">有效管理校园人员通行权限，保障校园安全</p>
    </div>
</footer>

<script>
    // 删除确认函数
    window.removeFromBlacklist = function(id) {
        if (confirm('确定要将此用户从黑名单中移除吗？此操作不可撤销。')) {
            window.location.href = '${pageContext.request.contextPath}/blacklistQuery.do?action=remove&id=' + id;
        }
    };

    // 页面加载动画
    document.addEventListener('DOMContentLoaded', function() {
        // 导航栏滚动效果
        window.addEventListener('scroll', function() {
            const header = document.querySelector('header');
            if (window.scrollY > 10) {
                header.classList.add('shadow-md');
                header.classList.remove('shadow-sm');
            } else {
                header.classList.remove('shadow-md');
                header.classList.add('shadow-sm');
            }
        });

        // 表格行动画增强
        const tableRows = document.querySelectorAll('tbody tr');
        tableRows.forEach((row, index) => {
            row.style.animation = `fadeIn 0.3s ease-in-out ${index * 0.05}s forwards`;
            row.style.opacity = '0';
        });
    });
</script>
</body>
</html>