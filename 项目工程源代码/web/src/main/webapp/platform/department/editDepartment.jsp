<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.platform.model.Department" %>
<%@ page import="java.sql.*" %>
<%@ page import="com.platform.Dao.DepartmentDao" %>
<%@ page import="com.platform.Dao.DaoException" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>修改部门信息</title>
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
    }
  </style>
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex items-center justify-center p-4">
<!-- 页面标题 -->
<div class="absolute top-6 left-6 md:left-10">
  <a href="${pageContext.request.contextPath}/platform/department/departmentManage.jsp" class="flex items-center gap-2 text-neutral-600 hover:text-primary transition-colors">
    <i class="fa fa-arrow-left text-lg"></i>
    <span class="text-sm md:text-base font-medium">返回</span>
  </a>
</div>

<div class="w-full max-w-md">
  <!-- 卡片容器 -->
  <div class="bg-white rounded-2xl p-6 md:p-8 card-shadow transition-all duration-300 hover:shadow-xl">
    <!-- 页面标题 -->
    <div class="mb-8 text-center">
      <h1 class="text-[clamp(1.5rem,3vw,2rem)] font-bold text-neutral-700 mb-2">修改部门信息</h1>
      <p class="text-neutral-500 text-sm">请填写或修改以下部门信息</p>
    </div>

    <!-- 表单 -->

    <form action="${pageContext.request.contextPath}/editDepartment.do" method="post" class="space-y-5">
      <input type="hidden" name="dept_id" value="${department.dept_id}">

      <!-- 部门类型 -->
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

      <!-- 部门名称 -->
      <div class="space-y-2">
        <label for="dept_name" class="block text-sm font-medium text-neutral-600">
          <i class="fa fa-tag mr-2"></i>部门名称
        </label>
        <div class="relative">
          <input type="text" id="dept_name" name="dept_name" value="${department.dept_name}"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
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
  <div class="mt-6 text-center text-sm text-neutral-500">
    <p>© 2025 部门管理系统</p>
  </div>
</div>
</body>
</html>
