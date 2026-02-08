<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>添加其他管理员信息结果</title>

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
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col items-center justify-center p-4">
<!-- 页面导航 -->
<div class="absolute top-6 left-6 md:left-10">
    <a href="${pageContext.request.contextPath}/platform/otherAdmin/otherAdminIndex.jsp" class="flex items-center gap-2 text-neutral-600 hover:text-primary transition-colors">
        <i class="fa fa-arrow-left text-lg"></i>
        <span class="text-sm md:text-base font-medium">返回</span>
    </a>
</div>

<!-- 主卡片 -->
<div class="w-full max-w-md bg-white rounded-2xl overflow-hidden card-shadow transition-all duration-300 hover:shadow-xl">
    <!-- 结果状态区域 -->
    <div class="bg-primary/10 px-6 py-8 text-center">
        <div class="inline-flex items-center justify-center w-16 h-16 rounded-full bg-primary/20 mb-4 animate-fade-in">
            <i class="fa fa-check text-primary text-2xl"></i>
        </div>
        <h1 class="text-[clamp(1.25rem,3vw,1.75rem)] font-bold text-neutral-700 mb-2 animate-slide-up">
            ${result}
        </h1>
        <p class="text-neutral-500 text-sm animate-slide-up" style="animation-delay: 0.1s">
            部门管理员信息已成功添加
        </p>
    </div>

    <!-- 管理员信息表格 -->
    <div class="p-6 animate-slide-up" style="animation-delay: 0.2s">
        <div class="overflow-x-auto">
            <table class="min-w-full divide-y divide-neutral-200">
                <tbody class="bg-white divide-y divide-neutral-200">
                <tr class="hover:bg-neutral-50 transition-colors">
                    <td class="px-4 py-3 text-sm font-medium text-neutral-600 w-1/3">
                        <i class="fa fa-user mr-2 text-primary"></i>管理员姓名
                    </td>
                    <td class="px-4 py-3 text-sm text-neutral-800">${otherAdmin.name}</td>
                </tr>
                <tr class="hover:bg-neutral-50 transition-colors">
                    <td class="px-4 py-3 text-sm font-medium text-neutral-600 w-1/3">
                        <i class="fa fa-id-card mr-2 text-primary"></i>管理员昵称
                    </td>
                    <td class="px-4 py-3 text-sm text-neutral-800">${otherAdmin.nickname}</td>
                </tr>
                <tr class="hover:bg-neutral-50 transition-colors">
                    <td class="px-4 py-3 text-sm font-medium text-neutral-600 w-1/3">
                        <i class="fa fa-building mr-2 text-primary"></i>管理员角色
                    </td>
                    <td class="px-4 py-3 text-sm text-neutral-800">${otherAdmin.role}</td>
                </tr>
                <tr class="hover:bg-neutral-50 transition-colors">
                    <td class="px-4 py-3 text-sm font-medium text-neutral-600 w-1/3">
                        <i class="fa fa-phone mr-2 text-primary"></i>联系电话
                    </td>
                    <td class="px-4 py-3 text-sm text-neutral-800">${otherAdmin.telephone}</td>
                </tr>
                </tbody>
            </table>
        </div>

        <!-- 操作按钮 -->
        <div class="mt-6 flex flex-col sm:flex-row gap-3">
            <a href="${pageContext.request.contextPath}/platform/otherAdmin/addOtherAdmin.jsp" class="flex-1 flex items-center justify-center gap-2 bg-white border border-neutral-300 hover:bg-neutral-50 text-neutral-700 font-medium py-3 px-4 rounded-lg shadow-sm transition-all duration-200">
                <i class="fa fa-plus-circle"></i>
                <span>添加新管理员</span>
            </a>
            <a href="${pageContext.request.contextPath}/platform/otherAdmin/searchOtherAdmin.jsp" class="flex-1 flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                <i class="fa fa-list"></i>
                <span>查看管理员列表</span>
            </a>
        </div>
    </div>
</div>

<!-- 页脚信息 -->
<div class="mt-6 text-center text-sm text-neutral-500 animate-fade-in" style="animation-delay: 0.3s">
    <p>© 2025 部门管理系统</p>
</div>
</body>
</html>