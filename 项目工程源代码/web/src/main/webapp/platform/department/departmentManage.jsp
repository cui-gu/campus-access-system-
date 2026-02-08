<%@ page import="com.platform.model.Department" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>客户信息管理系统</title>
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
            <i class="fa fa-building text-primary text-2xl"></i>
            <h1 class="text-xl font-bold text-neutral-700">部门信息管理系统</h1>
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

<!-- 主要内容区域 -->
<main class="flex-grow container mx-auto px-4 py-8">
    <!-- 消息提示区域 -->
    <div id="messageArea" class="mb-6">
        ${message}
    </div>

    <!-- 部门操作卡片 -->
    <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
        <!-- 添加部门模块 -->
        <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
            <div class="flex items-center gap-3 mb-5">
                <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                    <i class="fa fa-plus text-primary"></i>
                </div>
                <h3 class="text-lg font-semibold text-neutral-700">添加部门模块</h3>
            </div>
            <form action="${pageContext.request.contextPath}/AddDepartmentServlet.do" method="post" class="space-y-4">
                <div class="space-y-2">
                    <label for="Aid" class="block text-sm font-medium text-neutral-600">
                        <i class="fa fa-id-card-o mr-2"></i>部门号
                    </label>
                    <input type="text" id="Aid" name="Aid" required
                           class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
                </div>

                <div class="space-y-2">
                    <label for="type" class="block text-sm font-medium text-neutral-600">
                        <i class="fa fa-building-o mr-2"></i>部门类型
                    </label>
                    <div class="relative">
                        <select id="type" name="type" required
                                class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200 appearance-none pr-10">
                            <option value="">请选择部门类型</option>
                            <option value="admin">行政部门</option>
                            <option value="direct">直属部门</option>
                            <option value="college">学院</option>
                        </select>
                        <div class="pointer-events-none absolute inset-y-0 right-0 flex items-center px-3 text-neutral-400">
                            <i class="fa fa-chevron-down text-xs"></i>
                        </div>
                    </div>
                </div>

                <div class="space-y-2">
                    <label for="name" class="block text-sm font-medium text-neutral-600">
                        <i class="fa fa-tag mr-2"></i>部门名称
                    </label>
                    <input type="text" id="name" name="name" required
                           class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
                </div>

                <div class="pt-2 flex gap-3">
                    <button type="submit"
                            class="flex-1 flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                        <i class="fa fa-plus-circle"></i>
                        <span>添加部门</span>
                    </button>
                    <button type="reset"
                            class="flex-1 flex items-center justify-center gap-2 bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-3 px-4 rounded-lg shadow-sm transition-all duration-200 transform hover:-translate-y-0.5">
                        <i class="fa fa-refresh"></i>
                        <span>重置</span>
                    </button>
                </div>
            </form>
        </div>

        <!-- 模糊查询模块 -->
        <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
            <div class="flex items-center gap-3 mb-5">
                <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                    <i class="fa fa-search text-primary"></i>
                </div>
                <h3 class="text-lg font-semibold text-neutral-700">模糊查询部门模块</h3>
            </div>
            <form action="${pageContext.request.contextPath}/fuzzyQueryDepartment.do" method="post" class="flex gap-3">
                <div class="flex-grow">
                    <div class="relative">
                        <input type="text" name="name" size="15" placeholder="请输入部门姓名或编号"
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
            <div name="departments" id="fuzzycustomers" class="mt-5">
                ${fuzzydepartmentTable}
            </div>
        </div>
    </div>

    <!-- 部门查询卡片 -->
    <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
        <!-- 单个部门查询模块 -->
        <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
            <div class="flex items-center gap-3 mb-5">
                <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                    <i class="fa fa-id-card text-primary"></i>
                </div>
                <h3 class="text-lg font-semibold text-neutral-700">查询部门模块</h3>
            </div>
            <form action="${pageContext.request.contextPath}/FindDepartmentServlet.do" method="post" class="flex gap-3">
                <div class="flex-grow">
                    <div class="relative">
                        <input type="text" id="Fid" name="Fid" size="15" placeholder="请输入部门号"
                               class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
                        <div class="absolute inset-y-0 left-0 flex items-center pl-3 pointer-events-none">
                            <i class="fa fa-id-card-o text-neutral-400"></i>
                        </div>
                    </div>
                </div>
                <button type="submit"
                        class="whitespace-nowrap flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-6 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                    <i class="fa fa-search"></i>
                    <span>查询</span>
                </button>
            </form>
            <div name="department" id="department" class="mt-5">
                <div class="bg-neutral-50 rounded-xl p-5 border border-neutral-200">
                    <div class="grid grid-cols-2 gap-4">
                        <div>
                            <div class="text-sm text-neutral-500 mb-1">部门号:</div>
                            <div class="font-medium text-neutral-700">${department.dept_id}</div>
                        </div>
                        <div>
                            <div class="text-sm text-neutral-500 mb-1">部门类型:</div>
                            <div class="font-medium text-neutral-700">${department.type}</div>
                        </div>
                        <div class="col-span-2">
                            <div class="text-sm text-neutral-500 mb-1">部门名称:</div>
                            <div class="font-medium text-neutral-700">${department.dept_name}</div>
                        </div>
                    </div>
                    <div class="mt-4 pt-4 border-t border-neutral-200 flex gap-4">
                        <a href="${pageContext.request.contextPath}/editDepartment.do?dept_id=${department.dept_id}"
                           class="inline-flex items-center gap-1 text-primary hover:text-primary/80 transition-colors">
                            <i class="fa fa-pencil"></i>
                            <span>修改</span>
                        </a>
                        <a href="${pageContext.request.contextPath}/deleteDepartment.do?dept_id=${department.dept_id}" onclick="return confirm('确定要删除该部门吗？')"
                           class="inline-flex items-center gap-1 text-danger hover:text-danger/80 transition-colors">
                            <i class="fa fa-trash"></i>
                            <span>删除</span>
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- 所有部门查询模块 -->
        <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
            <div class="flex items-center gap-3 mb-5">
                <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
                    <i class="fa fa-list text-primary"></i>
                </div>
                <h3 class="text-lg font-semibold text-neutral-700">查询所有部门模块</h3>
            </div>
            <a href="${pageContext.request.contextPath}/FindDepartmentServlet.do"
               class="inline-flex items-center gap-2 bg-primary/10 hover:bg-primary/20 text-primary font-medium py-2 px-4 rounded-lg transition-all duration-200">
                <i class="fa fa-list-ul"></i>
                <span>查询所有部门</span>
            </a>
            <div name="departments" id="departments" class="mt-5">
                <div class="overflow-x-auto">
                    <table class="min-w-full divide-y divide-neutral-200">
                        <tbody class="bg-white divide-y divide-neutral-200">
                        ${departmentTable}
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</main>

<!-- 页脚 -->
<footer class="bg-white border-t border-neutral-200 py-6">
    <div class="container mx-auto px-4 text-center text-neutral-500 text-sm">
        <p>© 2025 部门信息管理系统 | 版权所有</p>
    </div>
</footer>
</body>
</html>
