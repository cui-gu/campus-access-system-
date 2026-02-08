<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理员登录</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css" rel="stylesheet">
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        secondary: '#4080FF',
                        neutral: {
                            100: '#F5F7FA',
                            200: '#E4E7ED',
                            300: '#C0C6CF',
                            400: '#909399',
                            500: '#606266',
                            600: '#303133',
                            700: '#1E1E1E',
                        }
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
                    boxShadow: {
                        'card': '0 10px 30px -5px rgba(0, 0, 0, 0.1)',
                        'card-hover': '0 20px 40px -5px rgba(0, 0, 0, 0.15)',
                    }
                }
            }
        }
    </script>
    <style type="text/tailwindcss">
        @layer utilities {
            .content-auto {
                content-visibility: auto;
            }
            .bg-gradient-blue {
                background: linear-gradient(135deg, #165DFF 0%, #4080FF 100%);
            }
            .text-gradient {
                background-clip: text;
                -webkit-background-clip: text;
                color: transparent;
                background-image: linear-gradient(135deg, #165DFF 0%, #4080FF 100%);
            }
            .input-focus {
                @apply focus:ring-2 focus:ring-primary/30 focus:border-primary transition-all duration-200;
            }
            .btn-hover {
                @apply hover:shadow-lg hover:-translate-y-0.5 transition-all duration-300;
            }
            .card-animation {
                @apply transition-all duration-500 ease-in-out;
            }
        }
    </style>
</head>
<body class="font-inter bg-gradient-to-br from-blue-50 to-indigo-50 min-h-screen flex items-center justify-center p-4">
<!-- 背景装饰元素 -->
<div class="fixed inset-0 overflow-hidden pointer-events-none">
    <div class="absolute top-1/4 -right-20 w-96 h-96 bg-primary/5 rounded-full blur-3xl"></div>
    <div class="absolute bottom-1/4 -left-20 w-80 h-80 bg-secondary/5 rounded-full blur-3xl"></div>
</div>

<div class="relative w-full max-w-md">
    <!-- 登录卡片 -->
    <div id="login-card" class="bg-white rounded-3xl shadow-card p-8 md:p-10 relative z-10 card-animation">
        <!-- 系统标志 -->
        <div class="text-center mb-8">
            <div class="inline-flex items-center justify-center w-20 h-20 rounded-full bg-gradient-blue mb-4 shadow-lg shadow-primary/20">
                <i class="fa-solid fa-shield-halved text-white text-3xl"></i>
            </div>
            <h1 class="text-[clamp(1.75rem,3vw,2.5rem)] font-bold text-neutral-700 tracking-tight">
                校园通行码管理系统
            </h1>
            <p class="text-neutral-400 mt-2 text-lg">管理员登录平台</p>
        </div>

        <!-- 已登录状态提示 -->
        <% if (session.getAttribute("admin") != null) { %>
        <div class="bg-orange-50 border border-orange-200 rounded-xl p-4 mb-6 animate-fade-in">
            <div class="flex items-start">
                <div class="flex-shrink-0 pt-0.5">
                    <i class="fa-solid fa-info-circle text-orange-500 text-lg"></i>
                </div>
                <div class="ml-3">
                    <p class="text-sm text-orange-700">
                        您已以 <strong class="font-medium"><%= session.getAttribute("admin") %></strong> 身份登录。
                    </p>
                    <div class="mt-2">
                        <a href="${pageContext.request.contextPath}/logout.do" class="text-sm font-medium text-primary hover:text-primary/80 transition-colors flex items-center">
                            <i class="fa-solid fa-sign-out-alt mr-1"></i> 点击此处退出登录
                        </a>
                    </div>
                </div>
            </div>
        </div>
        <% } else { %>
        <!-- 登录表单 -->
        <form action="${pageContext.request.contextPath}/login.do" method="post" class="space-y-6">
            <!-- 用户名/密码输入框 -->
            <div class="space-y-5">
                <div>
                    <label for="username" class="block text-sm font-medium text-neutral-600 mb-1.5">管理员ID</label>
                    <div class="relative">
                        <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                            <i class="fa-solid fa-user text-neutral-400 text-lg"></i>
                        </div>
                        <input
                                type="text"
                                id="username"
                                name="username"
                                placeholder="请输入管理员ID"
                                required
                                class="pl-12 w-full rounded-xl border border-neutral-200 py-4 px-4 text-neutral-600 placeholder-neutral-400 input-focus text-lg"
                                autocomplete="username"
                        >
                    </div>
                </div>

                <div>
                    <label for="password" class="block text-sm font-medium text-neutral-600 mb-1.5">密码</label>
                    <div class="relative">
                        <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                            <i class="fa-solid fa-lock text-neutral-400 text-lg"></i>
                        </div>
                        <input
                                type="password"
                                id="password"
                                name="password"
                                placeholder="请输入密码"
                                required
                                class="pl-12 w-full rounded-xl border border-neutral-200 py-4 px-4 text-neutral-600 placeholder-neutral-400 input-focus text-lg"
                                autocomplete="current-password"
                        >
                        <div class="absolute inset-y-0 right-0 pr-4 flex items-center">
                            <button type="button" id="toggle-password" class="text-neutral-400 hover:text-primary transition-colors">
                                <i class="fa-solid fa-eye-slash"></i>
                            </button>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 错误提示 -->
            <% if (request.getAttribute("error") != null) { %>
            <div class="bg-red-50 border border-red-200 rounded-lg p-3 animate-shake">
                <div class="flex items-center">
                    <i class="fa-solid fa-exclamation-circle text-red-500 mr-2"></i>
                    <p class="text-sm text-red-700"><%= request.getAttribute("error") %></p>
                </div>
            </div>
            <% } %>

            <!-- 登录按钮 -->
            <button
                    type="submit"
                    class="w-full bg-gradient-blue text-white py-4 px-4 rounded-xl font-medium btn-hover flex items-center justify-center text-lg"
            >
                <i class="fa-solid fa-right-to-bracket mr-2"></i>
                登录系统
            </button>

            <!-- 底部信息 -->
            <div class="text-center text-neutral-400 text-sm mt-6">
                <p>忘记密码？请联系系统管理员</p>
            </div>
        </form>
        <% } %>
    </div>

    <!-- 页脚信息 -->
    <div class="mt-8 text-center text-neutral-400 text-sm">
        <p>© 2025 校园通行码预约管理系统</p>
        <p class="mt-1">技术支持: 管理员团队</p>
    </div>
</div>

<!-- 交互脚本 -->
<script>
    // 页面载入动画
    document.addEventListener('DOMContentLoaded', () => {
        const loginCard = document.getElementById('login-card');
        loginCard.classList.add('opacity-0', 'translate-y-8');
        setTimeout(() => {
            loginCard.classList.remove('opacity-0', 'translate-y-8');
        }, 200);

        // 密码显示/隐藏切换
        const togglePassword = document.getElementById('toggle-password');
        const passwordInput = document.getElementById('password');

        togglePassword.addEventListener('click', () => {
            const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
            passwordInput.setAttribute('type', type);

            // 切换图标
            const icon = togglePassword.querySelector('i');
            if (type === 'text') {
                icon.classList.remove('fa-eye-slash');
                icon.classList.add('fa-eye');
            } else {
                icon.classList.remove('fa-eye');
                icon.classList.add('fa-eye-slash');
            }
        });
    });

    // 添加自定义动画类
    document.head.insertAdjacentHTML('beforeend', `
            <style>
                @keyframes fadeIn {
                    from { opacity: 0; transform: translateY(10px); }
                    to { opacity: 1; transform: translateY(0); }
                }
                .animate-fade-in {
                    animation: fadeIn 0.3s ease-out forwards;
                }

                @keyframes shake {
                    0%, 100% { transform: translateX(0); }
                    25% { transform: translateX(-5px); }
                    75% { transform: translateX(5px); }
                }
                .animate-shake {
                    animation: shake 0.5s ease-in-out;
                }
            </style>
        `);
</script>
</body>
</html>