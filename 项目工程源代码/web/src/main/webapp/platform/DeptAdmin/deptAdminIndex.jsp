<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>系统管理</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css" rel="stylesheet">
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        secondary: '#4080FF',
                        add: '#3B82F6', // 添加管理员主色调（蓝色）
                        query: '#10B981', // 查询管理员主色调（绿色）
                    },
                    fontFamily: {
                        inter: ['Inter', 'system-ui', 'sans-serif'],
                    },
                }
            }
        }
    </script>
    <style type="text/tailwindcss">
        @layer utilities {
            .content-auto {
                content-visibility: auto;
            }
            .management-card {
                @apply rounded-2xl p-8 text-white transition-all duration-300 transform hover:scale-105 hover:shadow-lg cursor-pointer;
            }
        }
    </style>
</head>
<body class="font-inter bg-gray-50 min-h-screen flex flex-col">
<!-- 顶部标题 -->
<header class="bg-white shadow-sm py-4 px-6">
    <div class="max-w-7xl mx-auto flex items-center justify-between">
        <div class="flex items-center">
            <i class="fa-solid fa-cogs text-primary text-xl mr-2"></i>
            <h1 class="text-xl font-bold text-gray-800">校园通行码管理系统</h1>
        </div>
        <nav>
            <ul class="flex items-center gap-6">
                <li><a href="${pageContext.request.contextPath}/platform/index.jsp" class="text-neutral-600 hover:text-primary transition-colors">
                    <i class="fa fa-home mr-1"></i>首页
                </a></li>
                <li><a href="${pageContext.request.contextPath}/platform/DeptAdmin/deptAdminIndex.jsp" class="text-primary font-medium border-b-2 border-primary pb-1">
                    <i class="fa fa-users mr-1"></i>部门管理员管理
                </a></li>
            </ul>
        </nav>
    </div>
</header>

<!-- 主内容区 -->
<main class="flex-1 flex items-center justify-center p-6">
    <div class="w-full max-w-4xl grid grid-cols-1 md:grid-cols-2 gap-8">
        <!-- 添加管理员卡片 -->
        <a href="${pageContext.request.contextPath}/AddDeptAdminServlet.do" class="management-card bg-add">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-user-plus text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">添加管理员</h2>
                <p class="text-white/80 text-center">创建新的部门管理员账户</p>
            </div>
        </a>

        <!-- 查询管理员卡片 -->
        <a href="${pageContext.request.contextPath}/platform/DeptAdmin/searchDeptAdmin.jsp" class="management-card bg-query">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-search text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">查询管理员</h2>
                <p class="text-white/80 text-center">搜索和管理部门管理员</p>
            </div>
        </a>
    </div>
</main>

<!-- 页脚 -->
<footer class="bg-white py-4 px-6 border-t border-gray-200">
    <div class="max-w-7xl mx-auto text-center text-gray-500 text-sm">
        <p>© 2025 校园通行码预约管理系统</p>
    </div>
</footer>
</body>
</html>