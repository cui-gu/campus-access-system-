<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <title>添加接待人</title>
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
</head>
<body class="font-inter bg-neutral-100 min-h-screen flex flex-col">
<!-- 顶部导航栏 -->
<header class="bg-white shadow-sm sticky top-0 z-50">
  <div class="container mx-auto px-4 py-4 flex justify-between items-center">
    <div class="flex items-center gap-3">
      <i class="fa fa-calendar-check-o text-primary text-2xl"></i>
      <h1 class="text-xl font-bold text-neutral-700">公务预约管理系统</h1>
    </div>
    <nav>
      <ul class="flex items-center gap-6">
        <li><a href="${pageContext.request.contextPath}/platform/index.jsp" class="text-neutral-600 hover:text-primary transition-colors">
          <i class="fa fa-home mr-1"></i>首页
        </a></li>
        <li><a href="${pageContext.request.contextPath}/platform/officialAppointment/officialAppointmentManage.jsp" class="text-primary font-medium border-b-2 border-primary pb-1">
          <i class="fa fa-calendar mr-1"></i>预约管理
        </a></li>
      </ul>
    </nav>
  </div>
</header>

<main class="flex-grow container mx-auto px-4 py-8">
  <div class="bg-white rounded-2xl p-6 card-shadow mb-8 max-w-2xl mx-auto">
    <h2 class="text-xl font-bold text-neutral-700 mb-6">
      <i class="fa fa-user-plus text-primary mr-2"></i> 添加接待人信息
    </h2>

    <form action="${pageContext.request.contextPath}/saveHost.do" method="post">
      <input type="hidden" name="appointmentId" value="${param.appointmentId}">

      <div class="space-y-4">
        <div>
          <label for="hostName" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-user mr-2"></i> 接待人姓名
          </label>
          <input type="text" id="hostName" name="hostName" required
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>

        <div>
          <label for="hostContact" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-phone mr-2"></i> 联系电话
          </label>
          <input type="tel" id="hostContact" name="hostContact" pattern="^1[3-9]\d{9}$" required
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200"
                 placeholder="请输入11位手机号码">
        </div>
      </div>

      <div class="mt-6 flex gap-4">
        <button type="submit" class="flex-1 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
          <i class="fa fa-save mr-2"></i> 保存接待人
        </button>
        <a href="${pageContext.request.contextPath}/platform/officialAppointment/officialAppointmentManage.jsp"
           class="flex-1 flex items-center justify-center bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-3 px-4 rounded-lg shadow-sm transition-all duration-200 transform hover:-translate-y-0.5">
          <i class="fa fa-arrow-left mr-2"></i> 返回
        </a>
      </div>
    </form>
  </div>
</main>

<footer class="bg-white border-t border-neutral-200 py-6">
  <div class="container mx-auto px-4 text-center text-neutral-500 text-sm">
    <p>© 2025 公务预约管理系统 | 版权所有</p>
  </div>
</footer>
</body>
</html>