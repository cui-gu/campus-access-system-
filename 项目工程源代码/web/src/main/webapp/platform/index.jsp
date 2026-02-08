<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
                        dept: '#3B82F6',     // 部门管理主色调（蓝色）
                        admin: '#10B981',    // 管理员管理主色调（绿色）
                        social: '#F59E0B',   // 社会公众预约主色调（橙色）
                        official: '#8B5CF6', // 公务预约主色调（紫色）
                        log: '#8B4513',      // 数据库日志主色调（棕色）
                        entrance: '#FFB6C1', // 回到入口处主色调（浅粉色）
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
                @apply rounded-2xl p-8 transition-all duration-300 transform hover:scale-105 hover:shadow-xl cursor-pointer;
            }
            .card-container {
                @apply w-full max-w-5xl grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6;
            }
            /* 彩蛋卡片特殊样式 */
            .magic-card {
                @apply bg-gradient-to-tr from-red-400 via-yellow-500 to-blue-500 text-black;
            }
            .magic-card i {
                @apply text-purple-600;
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
        <div class="flex items-center space-x-4">
            <!-- 根据登录状态显示不同按钮 -->
            <c:choose>
                <c:when test="${sessionScope.admin != null}">
                    <span class="text-gray-600">欢迎，${sessionScope.adminName}</span>
                    &nbsp;&nbsp;&nbsp;
                    <a href="${pageContext.request.contextPath}/logout.do" class="text-gray-500 hover:text-primary transition-colors duration-200">
                        <i class="fa-solid fa-sign-out mr-1"></i>退出登录
                    </a>
                    &nbsp;&nbsp;&nbsp;
                </c:when>
                <c:otherwise>
                    <a href="login.jsp" class="text-gray-500 hover:text-primary transition-colors duration-200">
                        <i class="fa-solid fa-sign-in mr-1"></i>登录
                    </a>
                </c:otherwise>
            </c:choose>

        </div>
    </div>
</header>

<main class="flex-1 flex items-center justify-center p-6">
    <div class="card-container">
        <!-- 部门管理卡片 -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/department/departmentManage.jsp" class="management-card bg-dept text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-building text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">部门管理</h2>
                <p class="text-white/80 text-center text-sm">管理学校的各个部门</p>
            </div>
        </a>

        <!-- 管理员管理卡片 -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/DeptAdmin/deptAdminIndex.jsp" class="management-card bg-admin text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-users text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">部门管理员管理</h2>
                <p class="text-white/80 text-center text-sm">管理部门管理员账户</p>
            </div>
        </a>

        <!-- 社会公众预约管理卡片 -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/socialAppointment/socialAppointmentManage.jsp" class="management-card bg-social text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-users text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">社会预约管理</h2>
                <p class="text-white/80 text-center text-sm">管理外部人员对校园资源的预约</p>
            </div>
        </a>

        <!-- 公务预约管理卡片 -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/officialAppointment/officialAppointmentManage.jsp" class="management-card bg-official text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-briefcase text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">公务预约管理</h2>
                <p class="text-white/80 text-center text-sm">管理校内公务活动对资源的预约</p>
            </div>
        </a>

        <!-- 数据库日志卡片 -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/log/logManagement.jsp" class="management-card bg-log text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-file-text text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">数据库日志</h2>
                <p class="text-white/80 text-center text-sm">查看系统操作日志</p>
            </div>
        </a>
        <!-- 新增：其他管理员管理卡片（珊瑚红色） -->
        <a href="${pageContext.request.contextPath}/jump.do?target=platform/otherAdmin/otherAdminIndex.jsp" class="management-card bg-[#FF6B6B] text-white">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-user-shield text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">其他管理员管理</h2>
                <p class="text-white/80 text-center text-sm">管理审计/学校管理员账户</p>
            </div>
        </a>
        <!-- 黑名单管理卡片 -->
        <a href="${pageContext.request.contextPath}/blacklistHome.do" class="management-card bg-red-600 text-white"> <!-- 红色主题色 -->
            <div class="flex flex-col items-center justify-center h-full">
                <!-- 黑名单图标：使用禁止符号 -->
                <i class="fa-solid fa-ban text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">黑名单管理</h2>
                <p class="text-white/80 text-center text-sm">管理禁止通行的人员名单</p> <!-- 说明文字修改 -->
            </div>
        </a>
        <!-- 彩蛋卡片 -->
        <a href="${pageContext.request.contextPath}/platform/easter-egg.jsp" class="management-card magic-card">
            <div class="flex flex-col items-center justify-center h-full">
                <i class="fa-solid fa-magic text-6xl mb-6"></i>
                <h2 class="text-2xl font-bold mb-2">彩蛋</h2>
                <p class="text-gray-800 text-center text-sm">点击触发色彩魔法</p>
            </div>
        </a>
    </div>
</main>

<!-- 页脚 -->
<footer class="bg-white py-4 px-6 border-t border-gray-200">
    <div class="max-w-7xl mx-auto flex items-center justify-between"> <!-- 添加 flex 布局并设置两端对齐 -->
        <!-- 左侧保留原有版权信息 -->
        <div class="text-gray-500 text-sm">
            <p>© 2025 校园通行码预约管理系统</p>
        </div>

        <!-- 新增右侧容器放置退出后台链接 -->
        <div class="text-sm">
            <a href="${pageContext.request.contextPath}/index.jsp"
               class="text-primary hover:underline transition-colors duration-200 flex items-center space-x-1"> <!-- 基础样式 -->
                <i class="fa-solid fa-arrow-left text-sm"></i> <!-- 小尺寸图标 -->
                <span>退出后台</span>
            </a>
        </div>
    </div>
</footer>
</body>
</html>