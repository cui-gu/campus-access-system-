<%@ page import="com.platform.model.DeptAdmin" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>部门管理员管理系统</title>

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
            .hover-lift {
                @apply transition-all duration-300 hover:-translate-y-1 hover:shadow-xl;
            }
            .table-row-animate {
                @apply transition-all duration-200 hover:bg-primary/5;
            }
        }
    </style>
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col">
<!-- 顶部导航栏 -->
<header class="bg-white shadow-sm sticky top-0 z-50">
    <div class="container mx-auto px-4 py-4 flex justify-between items-center">
        <div class="flex items-center gap-3">
            <i class="fa fa-user-shield text-primary text-2xl"></i>
            <h1 class="text-xl font-bold text-neutral-700">部门管理员管理系统</h1>
        </div>
        <nav>
            <ul class="flex items-center gap-6">
                <li><a href="${pageContext.request.contextPath}/platform/index.jsp" class="text-neutral-600 hover:text-primary transition-colors">
                    <i class="fa fa-home mr-1"></i>首页
                </a></li>
                <li><a href="${pageContext.request.contextPath}/platform/DeptAdmin/addDeptAdmin.jsp" class="text-primary font-medium border-b-2 border-primary pb-1">
                    <i class="fa fa-users mr-1"></i>管理员添加
                </a></li>
            </ul>
        </nav>
    </div>
</header>

<!-- 主要内容区域 -->
<main class="flex-grow container mx-auto px-4 py-8">
    <!-- 消息提示区域 -->
    <div id="messageArea" class="mb-6">
        ${message}
    </div>

    <!-- 模糊查询模块 -->
    <div class="bg-white rounded-2xl p-6 card-shadow hover-lift mb-8">
        <div class="flex items-center gap-3 mb-5">
            <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                <i class="fa fa-search text-primary"></i>
            </div>
            <h3 class="text-lg font-semibold text-neutral-700">模糊查询管理员</h3>
        </div>
        <form action="${pageContext.request.contextPath}/fuzzyQueryDeptAdmin.do" method="post" class="flex gap-3">
            <div class="flex-grow">
                <div class="relative">
                    <input type="text" name="nickname" size="15" placeholder="请输入管理员姓名或昵称"
                           class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
                    <div class="absolute inset-y-0 left-0 flex items-center pl-3 pointer-events-none">
                        <i class="fa fa-search text-neutral-400"></i>
                    </div>
                </div>
            </div>
            <button type="submit"
                    class="whitespace-nowrap flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-6 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                <i class="fa fa-check-circle"></i>
                <span>确定</span>
            </button>
        </form>
        <div name="deptAdmins" id="deptAdmintable" class="mt-5">
            <div class="overflow-x-auto">
                <table class="min-w-full divide-y divide-neutral-200">
                    ${fuzzyDeptAdminTable}
                </table>
            </div>
        </div>
    </div>

    <!-- 部门管理员查询卡片 -->
    <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
        <div class="flex items-center gap-3 mb-5">
            <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                <i class="fa fa-list text-primary"></i>
            </div>
            <h3 class="text-lg font-semibold text-neutral-700">查询所有管理员</h3>
        </div>
        <a href="${pageContext.request.contextPath}/FindAllDeptAdminServlet.do"
           class="inline-flex items-center gap-2 bg-primary/10 hover:bg-primary/20 text-primary font-medium py-2 px-4 rounded-lg transition-all duration-200">
            <i class="fa fa-list-ul"></i>
            <span>查询所有管理员</span>
        </a>
        <div class="mt-5">
            <div class="overflow-x-auto">
                <table class="min-w-full divide-y divide-neutral-200">
                    ${deptAdminTable}
                </table>
            </div>
        </div>
    </div>
</main>

<!-- 页脚 -->
<footer class="bg-white border-t border-neutral-200 py-6">
    <div class="container mx-auto px-4 text-center text-neutral-500 text-sm">
        <p>© 2025 部门管理员管理系统 | 版权所有</p>
    </div>
</footer>
</body>
</html>