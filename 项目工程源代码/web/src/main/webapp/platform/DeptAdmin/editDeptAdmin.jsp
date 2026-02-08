<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.platform.model.DeptAdmin" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>修改部门管理员信息</title>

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
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col items-center justify-center p-4">
<!-- 页面导航 -->
<div class="absolute top-6 left-6 md:left-10">
    <a href="${pageContext.request.contextPath}/platform/DeptAdmin/searchDeptAdmin.jsp" class="flex items-center gap-2 text-neutral-600 hover:text-primary transition-colors">
        <i class="fa fa-arrow-left text-lg"></i>
        <span class="text-sm md:text-base font-medium">返回</span>
    </a>
</div>

<!-- 主卡片 -->
<div class="w-full max-w-md bg-white rounded-2xl overflow-hidden card-shadow transition-all duration-300 hover:shadow-xl animate-fade-in">
    <!-- 卡片头部 -->
    <div class="bg-primary px-6 py-6">
        <h1 class="text-[clamp(1.25rem,3vw,1.75rem)] font-bold text-white">
            <i class="fa fa-user-edit mr-2"></i>修改部门管理员信息
        </h1>
    </div>

    <!-- 表单内容 -->
    <form action="${pageContext.request.contextPath}/editDeptAdmin.do" method="post" class="p-6 animate-slide-up" style="animation-delay: 0.1s">
        <input type="hidden" name="nickname" value="${deptAdmin.nickname}">

        <!-- 管理员姓名 -->
        <div class="mb-5">
            <label for="name" class="block text-sm font-medium text-neutral-700 mb-1">
                <i class="fa fa-user mr-2 text-primary"></i>管理员姓名
            </label>
            <div class="relative">
                <input type="text" id="name" name="name" value="${deptAdmin.name}"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
            </div>
        </div>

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
                    <%
                        java.util.ArrayList<String> departmentNames = (java.util.ArrayList<String>) request.getAttribute("departmentNames");
                        if (departmentNames != null) {
                            for (String deptName : departmentNames) {
                                String selected = deptName.equals(request.getAttribute("deptAdmin.deptName")) ? "selected" : "";
                    %>
                    <option value="<%= deptName %>" <%= selected %>><%= deptName %></option>
                    <%
                            }
                        }
                    %>
                </select>
                <!-- 自定义下拉箭头 -->
                <div class="pointer-events-none absolute inset-y-0 right-0 flex items-center px-3 text-neutral-500">
                    <i class="fa fa-chevron-down text-xs transition-transform duration-200"></i>
                </div>
            </div>
        </div>
        <!-- 联系电话 -->
        <div class="mb-6">
            <label for="telephone" class="block text-sm font-medium text-neutral-700 mb-1">
                <i class="fa fa-phone mr-2 text-primary"></i>联系电话
            </label>
            <div class="relative">
                <input type="text" id="telephone" name="telephone" value="${deptAdmin.telephone}"
                       class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                       required>
            </div>
        </div>

        <!-- 提交按钮 -->
        <div class="pt-3">
            <button type="submit"
                    class="w-full flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
                <i class="fa fa-check-circle"></i>
                <span>提交修改</span>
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