<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>添加部门管理员</title>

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
                        neutral: {
                            100: '#F5F7FA',
                            200: '#E4E7ED',
                            300: '#C0C4CC',
                            400: '#909399',
                            500: '#606266',
                            600: '#303133',
                            700: '#1E1E20',
                        }
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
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
            .form-focus {
                @apply ring-2 ring-primary/50 ring-offset-1 border-primary;
            }
            .card-shadow {
                @apply shadow-lg shadow-neutral-200/50;
            }
            .animate-fade-in {
                animation: fadeIn 0.5s ease-in-out;
            }
            .animate-slide-up {
                animation: slideUp 0.5s ease-out;
            }
        }

        @keyframes fadeIn {
            from { opacity: 0; }
            to { opacity: 1; }
        }

        @keyframes slideUp {
            from { transform: translateY(20px); opacity: 0; }
            to { transform: translateY(0); opacity: 1; }
        }
    </style>
    <!-- 在表单底部添加JavaScript验证代码 -->
    <script>
        document.querySelector('form').addEventListener('submit', function(e) {
            const passwordInput = document.getElementById('password');
            const password = passwordInput.value.trim();

            // 密码复杂度正则表达式（8位以上，包含数字、大小写字母、特殊字符）
            const passwordRegex = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+{}\[\]:;<>,.?~\\-])[^\s]{8,}$/;

            if (!passwordRegex.test(password)) {
                e.preventDefault(); // 阻止表单提交
                alert('密码需满足以下条件：\n' +
                    '1. 长度至少8位\n' +
                    '2. 包含数字、小写字母、大写字母和特殊字符（!@#$%^&*等）');

                // 给密码输入框添加错误样式
                passwordInput.classList.add('border-red-500', 'ring-red-500/50');

                // 清除其他可能的错误样式
                passwordInput.addEventListener('input', function() {
                    this.classList.remove('border-red-500', 'ring-red-500/50');
                });
            }
        });
    </script>
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col items-center justify-center p-4">
<!-- 页面导航 -->
<div class="absolute top-6 left-6 md:left-10">
    <a href="${pageContext.request.contextPath}/platform/DeptAdmin/deptAdminIndex.jsp" class="flex items-center gap-2 text-neutral-600 hover:text-primary transition-colors">
        <i class="fa fa-arrow-left text-lg"></i>
        <span class="text-sm md:text-base font-medium">返回</span>
    </a>
</div>

<!-- 主卡片 -->
<div class="w-full max-w-md bg-white rounded-2xl overflow-hidden card-shadow transition-all duration-300 hover:shadow-xl animate-fade-in">
    <!-- 卡片头部 -->
    <div class="bg-primary px-6 py-6">
        <h1 class="text-[clamp(1.25rem,3vw,1.75rem)] font-bold text-white">
            <i class="fa fa-user-plus mr-2"></i>添加部门管理员
        </h1>
    </div>

    <!-- 表单内容 -->
    <form action="${pageContext.request.contextPath}/AddDeptAdminServlet.do" method="post" class="p-6 animate-slide-up" style="animation-delay: 0.1s">
        <!-- 管理员姓名 -->
        <div class="mb-5">
            <label for="name" class="block text-sm font-medium text-neutral-700 mb-1 flex items-center">
                <i class="fa fa-user mr-2 text-primary"></i>管理员姓名
            </label>
            <div class="relative">
                <input type="text" id="name" name="name"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
            </div>
        </div>

        <!-- 登录名 -->
        <div class="mb-5">
            <label for="nickname" class="block text-sm font-medium text-neutral-700 mb-1 flex items-center">
                <i class="fa fa-id-card mr-2 text-primary"></i>登录名
            </label>
            <div class="relative">
                <input type="text" id="nickname" name="nickname"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
            </div>
        </div>

        <!-- 密码 -->
        <div class="mb-5">
            <label for="password" class="block text-sm font-medium text-neutral-700 mb-1 flex items-center">
                <i class="fa fa-lock mr-2 text-primary"></i>密码
            </label>
            <div class="relative">
                <input type="password" id="password" name="password"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
                <!-- 密码强度提示 -->
                <div id="passwordStrength" class="text-sm text-red-500 absolute right-0 bottom-[-1.5rem]"></div>
            </div>
        </div>

        <!-- 添加实时校验脚本 -->
        <script>
            const passwordInput = document.getElementById('password');
            const strengthMsg = document.getElementById('passwordStrength');

            passwordInput.addEventListener('input', function() {
                const password = this.value;
                const regex = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+{}\[\]:;<>,.?~\\-])[^\s]{8,}$/;

                if (password.length < 8) {
                    strengthMsg.textContent = "密码长度至少8位";
                } else if (!regex.test(password)) {
                    strengthMsg.textContent = "需包含数字、大小写字母和特殊字符";
                } else {
                    strengthMsg.textContent = ""; // 验证通过时清空提示
                }
            });
        </script>

        <!-- 所在部门 -->
        <div class="mb-5">
            <label for="deptName" class="block text-sm font-medium text-neutral-700 mb-1 flex items-center">
                <i class="fa fa-building mr-2 text-primary"></i>所在部门
            </label>
            <div class="relative">
                <select id="deptName" name="deptName"
                        class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm appearance-none focus:outline-none focus:form-focus transition-all duration-200 pr-10"
                        required>
                    <option value="" disabled selected>请选择部门</option>
                    <c:if test="${not empty departmentNames}">
                        <c:forEach items="${departmentNames}" var="deptName">
                            <option value="${deptName}">${deptName}</option>
                        </c:forEach>
                    </c:if>
                </select>
                <!-- 自定义下拉箭头 -->
                <div class="pointer-events-none absolute inset-y-0 right-0 flex items-center px-3 text-neutral-500">
                    <i class="fa fa-chevron-down text-xs transition-transform duration-200"></i>
                </div>
            </div>
        </div>

        <!-- 联系电话 -->
        <div class="mb-6">
            <label for="telephone" class="block text-sm font-medium text-neutral-700 mb-1 flex items-center">
                <i class="fa fa-phone mr-2 text-primary"></i>联系电话
            </label>
            <div class="relative">
                <input type="text" id="telephone" name="telephone"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
            </div>
        </div>

        <!-- 提交按钮 -->
        <div class="pt-3">
            <button type="submit"
                    class="w-full flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                <i class="fa fa-plus-circle"></i>
                <span>添加管理员</span>
            </button>
        </div>
    </form>
</div>

<!-- 页脚信息 -->
<div class="mt-6 text-center text-sm text-neutral-500 animate-fade-in" style="animation-delay: 0.2s">
    <p>© 2025 部门管理系统</p>
</div>
</body>
</html>