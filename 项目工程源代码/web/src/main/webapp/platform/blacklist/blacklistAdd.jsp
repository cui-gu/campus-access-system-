<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>添加黑名单 - 校园通行码系统</title>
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
            .input-focus {
                @apply focus:ring-2 focus:ring-primary/50 focus:border-primary transition-all duration-300;
            }
            .btn-submit {
                @apply bg-danger hover:bg-danger/90 text-white font-medium py-2.5 px-6 rounded-lg shadow-md flex items-center justify-center transition-all duration-300 transform hover:-translate-y-0.5 hover:shadow-lg;
            }
            .form-group {
                @apply mb-4;
            }
            .label-text {
                @apply block text-sm font-medium text-gray-700 mb-1.5;
            }
            .error-message {
                @apply text-danger text-sm mt-1;
            }
        }
    </style>

    <style>
        /* 基础动画 */
        .fade-in {
            animation: fadeIn 0.3s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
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
            <i class="fa fa-ban text-danger text-xl"></i>
            <h1 class="text-lg font-bold text-dark">黑名单管理</h1>
        </div>
        <div>
            <a href="${pageContext.request.contextPath}/blacklistHome.do" class="text-gray-600 hover:text-primary transition-colors duration-200 flex items-center">
                <i class="fa fa-arrow-left mr-1"></i>返回
            </a>
        </div>
    </div>
</header>

<main class="flex-1 container mx-auto px-4 py-6 fade-in">
    <div class="max-w-3xl mx-auto">
        <!-- 页面标题 -->
        <div class="mb-8 text-center">
            <h2 class="text-[clamp(1.5rem,3vw,2rem)] font-bold text-dark mb-2">添加用户到黑名单</h2>
            <p class="text-gray-500">将违规用户添加到黑名单，限制其通行权限</p>
        </div>

        <!-- 添加黑名单表单 -->
        <div class="bg-white rounded-2xl shadow-card p-6 md:p-8 fade-in">
            <!-- 错误消息显示 -->
            <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="bg-red-50 border-l-4 border-red-500 text-red-700 p-4 rounded-r-lg mb-6 fade-in">
                <%= request.getAttribute("errorMessage") %>
            </div>
            <% } %>

            <form action="${pageContext.request.contextPath}/blacklistAdd.do" method="post" class="space-y-6">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                    <!-- 用户ID（改为身份证号功能） -->
                    <div class="form-group">
                        <label for="userId" class="label-text">身份证号 <span class="text-danger">*</span></label>
                        <input type="text" id="userId" name="userId" required
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg input-focus"
                               placeholder="请输入18位身份证号码">
                        <div id="idCardError" class="error-message hidden">请输入有效的18位身份证号码</div>
                    </div>

                    <!-- 用户名 -->
                    <div class="form-group">
                        <label for="userName" class="label-text">用户名 <span class="text-danger">*</span></label>
                        <input type="text" id="userName" name="userName" required
                               class="w-full px-4 py-3 border border-gray-300 rounded-lg input-focus"
                               placeholder="请输入用户名">
                    </div>
                </div>

                <!-- 拉黑原因 -->
                <div class="form-group">
                    <label for="reason" class="label-text">拉黑原因 <span class="text-danger">*</span></label>
                    <textarea id="reason" name="reason" rows="4" required
                              class="w-full px-4 py-3 border border-gray-300 rounded-lg input-focus"
                              placeholder="请详细说明拉黑原因..."></textarea>
                </div>

                <!-- 提交按钮 -->
                <div class="pt-4 flex justify-end">
                    <button type="submit" class="btn-submit">
                        <i class="fa fa-ban mr-2"></i>加入黑名单
                    </button>
                </div>
            </form>
        </div>
    </div>
</main>

<footer class="bg-white border-t border-gray-200 py-4 mt-8">
    <div class="container mx-auto px-4 text-center text-gray-500 text-sm">
        <p>© ${year} 校园通行码管理系统</p>
    </div>
</footer>

<script>
    // 页面加载完成后执行
    document.addEventListener('DOMContentLoaded', function() {
        // 身份证验证正则表达式（严格18位）
        const idCardRegex = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/;

        // 获取身份证输入和错误提示元素（注意：这里使用userId元素ID）
        const idCardInput = document.getElementById('userId');
        const idCardError = document.getElementById('idCardError');

        // 实时验证身份证
        if (idCardInput && idCardError) {
            idCardInput.addEventListener('input', function() {
                const idCard = this.value.trim();

                if (idCard && !idCardRegex.test(idCard)) {
                    idCardError.classList.remove('hidden');
                    this.classList.add('border-danger');
                    this.classList.remove('border-gray-300');
                } else {
                    idCardError.classList.add('hidden');
                    this.classList.remove('border-danger');
                    this.classList.add('border-gray-300');
                }
            });

            // 表单提交时验证
            const form = document.querySelector('form');
            if (form) {
                form.addEventListener('submit', function(e) {
                    const idCard = idCardInput.value.trim();

                    if (idCard && !idCardRegex.test(idCard)) {
                        idCardError.classList.remove('hidden');
                        idCardInput.classList.add('border-danger');
                        e.preventDefault();
                    }
                });
            }
        }
    });
</script>
</body>
</html>