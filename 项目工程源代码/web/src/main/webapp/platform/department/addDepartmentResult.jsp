<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>添加部门信息结果</title>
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
            .result-animation {
                @apply animate-[fadeIn_0.5s_ease-in-out];
            }
            @keyframes fadeIn {
                0% { opacity: 0; transform: translateY(10px); }
                100% { opacity: 1; transform: translateY(0); }
            }
        }
    </style>
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col items-center justify-center p-4">
<!-- 返回按钮 -->
<div class="absolute top-6 left-6 md:left-10">
    <a href="${pageContext.request.contextPath}/platform/department/departmentManage.jsp" class="flex items-center gap-2 text-neutral-600 hover:text-primary transition-colors">
        <i class="fa fa-arrow-left text-lg"></i>
        <span class="text-sm md:text-base font-medium">返回</span>
    </a>
</div>

<!-- 结果卡片 -->
<div class="bg-white rounded-2xl p-8 max-w-md w-full card-shadow result-animation">
    <!-- 结果图标和标题 -->
    <div class="text-center mb-8">
        <div class="inline-flex items-center justify-center w-16 h-16 rounded-full bg-secondary/10 text-secondary mb-4">
            <i class="fa fa-check-circle text-3xl"></i>
        </div>
        <h4 class="text-2xl font-bold text-neutral-700">${result}</h4>
    </div>

    <!-- 部门信息详情 -->
    <div class="space-y-4 mb-8">
        <!-- 部门号行 -->
        <div class="flex items-center p-4 bg-neutral-50 rounded-xl">
            <div class="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mr-4 flex-shrink-0">
                <i class="fa-regular fa-id-card text-primary"></i> <!-- 改为 fa-regular fa-id-card -->
            </div>
            <div>
                <div class="text-sm text-neutral-500">部门号</div>
                <div class="font-medium text-neutral-700">${department.dept_id}</div>
            </div>
        </div>

        <!-- 部门类型行 -->
        <div class="flex items-center p-4 bg-neutral-50 rounded-xl">
            <div class="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mr-4 flex-shrink-0">
                <i class="fa-regular fa-building text-primary"></i> <!-- 改为 fa-regular fa-building -->
            </div>
            <div>
                <div class="text-sm text-neutral-500">部门类型</div>
                <div class="font-medium text-neutral-700">${department.type}</div>
            </div>
        </div>

        <div class="flex items-center p-4 bg-neutral-50 rounded-xl">
            <div class="w-12 h-12 rounded-lg bg-primary/10 flex items-center justify-center mr-4 flex-shrink-0">
                <i class="fa fa-tag text-primary"></i>
            </div>
            <div>
                <div class="text-sm text-neutral-500">部门名称</div>
                <div class="font-medium text-neutral-700">${department.dept_name}</div>
            </div>
        </div>
    </div>

    <!-- 操作按钮 -->
    <div class="flex gap-4">
        <a href="${pageContext.request.contextPath}/platform/department/departmentManage.jsp" class="flex-1 flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
            <i class="fa fa-plus-circle"></i>
            <span>继续添加</span>
        </a>
        <a href="${pageContext.request.contextPath}/platform/department/departmentManage.jsp" class="flex-1 flex items-center justify-center gap-2 bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-3 px-4 rounded-lg shadow-sm transition-all duration-200 transform hover:-translate-y-0.5">
            <i class="fa fa-list"></i>
            <span>查看列表</span>
        </a>
    </div>
</div>

<!-- 页脚信息 -->
<div class="mt-8 text-center text-sm text-neutral-500">
    <p>© 2025 部门管理系统</p>
</div>
</body>
</html>
