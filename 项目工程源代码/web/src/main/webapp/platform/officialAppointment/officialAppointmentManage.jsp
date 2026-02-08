<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>公务预约管理</title>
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
      .animate-fade-in {
        animation: fadeIn 0.3s ease-out forwards;
      }
    }

    /* 添加淡入动画 */
    @keyframes fadeIn {
      from { opacity: 0; transform: translateY(-10px); }
      to { opacity: 1; transform: translateY(0); }
    }
  </style>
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

<!-- 主要内容区域 -->
<main class="flex-grow container mx-auto px-4 py-8">
  <!-- 消息提示区域 -->
  <div id="messageArea" class="mb-6">
    ${message}
  </div>

  <!-- 预约查询卡片 -->
  <div class="bg-white rounded-2xl p-6 card-shadow mb-8">
    <div class="flex items-center gap-3 mb-6">
      <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
        <i class="fa fa-search text-primary"></i>
      </div>
      <h3 class="text-lg font-semibold text-neutral-700">公务预约查询</h3>
    </div>

    <form action="${pageContext.request.contextPath}/officialAppointmentList.do" method="post" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
      <!-- 左侧查询条件 -->
      <div class="space-y-4">
        <div>
          <label for="applyDate" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-calendar mr-2"></i>申请日期
          </label>
          <input type="date" id="applyDate" name="applyDate"
                 value="${param.applyDate}"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>

        <div>
          <label for="appointmentDate" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-calendar-check-o mr-2"></i>预约日期
          </label>
          <input type="date" id="appointmentDate" name="appointmentDate"
                 value="${param.appointmentDate}"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>

        <div>
          <label for="campus" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-university mr-2"></i>预约校区
          </label>
          <select id="campus" name="campus"
                  class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
            <option value="" ${param.campus == null ? 'selected' : ''}>请选择校区</option>
            <option value="屏峰校区" ${param.campus == '屏峰校区' ? 'selected' : ''}>屏峰校区</option>
            <option value="朝晖校区" ${param.campus == '朝晖校区' ? 'selected' : ''}>朝晖校区</option>
            <option value="莫干山校区" ${param.campus == '莫干山校区' ? 'selected' : ''}>莫干山校区</option>
          </select>
        </div>
      </div>


      <!-- 右侧查询条件 -->
      <div class="space-y-4">
        <div>
          <label for="unit" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-building mr-2"></i>所在单位
          </label>
          <input type="text" id="unit" name="unit"
                 value="${param.unit}"
                 placeholder="请输入单位名称"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>

        <div>
          <label for="applicantName" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-user mr-2"></i>预约人姓名
          </label>
          <input type="text" id="applicantName" name="applicantName"
                 value="${param.applicantName}"
                 placeholder="请输入姓名"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>

        <div>
          <label for="idCard" class="block text-sm font-medium text-neutral-600 mb-1">
            <i class="fa fa-id-card mr-2"></i>身份证号
          </label>
          <input type="text" id="idCard" name="idCard"
                 value="${param.idCard}"
                 placeholder="请输入身份证号"
                 class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
        </div>
      </div>

      <!-- 扩展查询条件 -->
      <div class="space-y-4 md:col-span-3">
        <div class="grid grid-cols-1 md:grid-cols-2 gap-5">
          <div>
            <label for="officialDepartment" class="block text-sm font-medium text-neutral-600 mb-1">
              <i class="fa fa-building-o mr-2"></i>公务访问部门
            </label>
            <input type="text" id="officialDepartment" name="officialDepartment"
                   value="${param.officialDepartment}"
                   placeholder="请输入部门名称"
                   class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
          </div>

          <div>
            <label for="officialHost" class="block text-sm font-medium text-neutral-600 mb-1">
              <i class="fa fa-user-secret mr-2"></i>公务访问接待人
            </label>
            <input type="text" id="officialHost" name="officialHost"
                   value="${param.officialHost}"
                   placeholder="请输入接待人姓名"
                   class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
          </div>

          <div>
            <label for="auditStatus" class="block text-sm font-medium text-neutral-600 mb-1">
              <i class="fa fa-filter mr-2"></i>审核状态
            </label>
            <select id="auditStatus" name="auditStatus"
                    class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200 appearance-none pr-10">
              <option value="">全部</option>
              <option value="0" ${param.auditStatus == '0' ? 'selected' : ''}>待审核</option>
              <option value="1" ${param.auditStatus == '1' ? 'selected' : ''}>已通过</option>
              <option value="2" ${param.auditStatus == '2' ? 'selected' : ''}>已拒绝</option>
            </select>
          </div>
        </div>
      </div>

      <!-- 底部按钮区域 -->
      <div class="flex items-end">
        <div class="w-full flex gap-4">
          <button type="submit"
                  class="flex-1 flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
            <i class="fa fa-search"></i>
            <span>查询预约</span>
          </button>
          <button type="reset"
                  class="flex-1 flex items-center justify-center gap-2 bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-3 px-4 rounded-lg shadow-sm transition-all duration-200 transform hover:-translate-y-0.5">
            <i class="fa fa-refresh"></i>
            <span>重置</span>
          </button>
        </div>
      </div>
    </form>

    <!-- 查询结果表格 -->
    <div class="mt-8">
      <div class="overflow-x-auto">
        ${appointmentTable}
      </div>
    </div>
    <!-- 统计功能区域 -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-8 mb-8">
      <!-- 统计条件卡片 -->
      <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
        <div class="flex items-center gap-3 mb-5">
          <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
            <i class="fa fa-bar-chart text-primary"></i>
          </div>
          <h3 class="text-lg font-semibold text-neutral-700">预约统计</h3>
        </div>

        <form action="${pageContext.request.contextPath}/statisticsOfficialAppointment.do" method="post" class="space-y-5">
          <div class="grid grid-cols-1 md:grid-cols-2 gap-5">
            <div>
              <label for="yearMonth" class="block text-sm font-medium text-neutral-600 mb-1">
                <i class="fa fa-calendar mr-2"></i>统计月度
              </label>
              <input type="month" id="yearMonth" name="yearMonth"
                     value="${param.yearMonth}"
                     class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
            </div>
            <div>
              <label for="statType" class="block text-sm font-medium text-neutral-600 mb-1">
                <i class="fa fa-calendar mr-2"></i>统计类型
              </label>
              <select id="statType" name="statType"
                      class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200 appearance-none pr-10">
                <option value="apply" ${statType == 'apply' ? 'selected' : ''}>按申请日期统计</option>
                <option value="appointment" ${statType == 'appointment' ? 'selected' : ''}>按进校日期统计</option>
              </select>
            </div>

            <div>
              <label for="tcampus" class="block text-sm font-medium text-neutral-600 mb-1">
                <i class="fa fa-university mr-2"></i>预约校区
              </label>
              <select id="tcampus" name="tcampus"
                      class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200 appearance-none pr-10">
                <option value="" ${param.campus == null ? 'selected' : ''}>全部校区</option>
                <option value="朝晖校区" ${param.campus == '朝晖校区' ? 'selected' : ''}>朝晖校区</option>
                <option value="屏峰校区" ${param.campus == '屏峰校区' ? 'selected' : ''}>屏峰校区</option>
                <option value="莫干山校区" ${param.campus == '莫干山校区' ? 'selected' : ''}>莫干山校区</option>
              </select>
            </div>

            <div>
              <label for="tofficialDepartment" class="block text-sm font-medium text-neutral-600 mb-1">
                <i class="fa fa-building-o mr-2"></i>公务访问部门
              </label>
              <input type="text" id="tofficialDepartment" name="tofficialDepartment"
                     value="${param.officialDepartment}"
                     class="w-full px-4 py-3 bg-white border border-neutral-300 rounded-lg shadow-sm focus:outline-none focus:form-focus transition-all duration-200">
            </div>
          </div>

          <div class="pt-2">
            <button type="submit"
                    class="w-full flex items-center justify-center gap-2 bg-primary hover:bg-primary/90 text-white font-medium py-3 px-4 rounded-lg shadow-md transition-all duration-200 transform hover:-translate-y-0.5 hover:shadow-lg">
              <i class="fa fa-line-chart"></i>
              <span>生成统计数据</span>
            </button>
          </div>
        </form>
      </div>

      <!-- 统计结果卡片 -->
      <div class="bg-white rounded-2xl p-6 card-shadow hover-lift">
        <div class="flex items-center gap-3 mb-5">
          <div class="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
            <i class="fa fa-pie-chart text-primary"></i>
          </div>
          <h3 class="text-lg font-semibold text-neutral-700">统计结果</h3>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-2 gap-5">
          <div class="bg-neutral-50 rounded-xl p-5 border border-neutral-200">
            <div class="text-sm text-neutral-500 mb-1">${statType == 'apply' ? '申请次数' : '预约次数'}</div>
            <div class="text-3xl font-bold text-primary mt-1">${appointmentCount}</div>
            <div class="text-xs text-neutral-400 mt-2">
              <i class="fa fa-clock-o mr-1"></i>统计时段: ${statPeriod}
            </div>
          </div>

          <div class="bg-neutral-50 rounded-xl p-5 border border-neutral-200">
            <div class="text-sm text-neutral-500 mb-1">${statType == 'apply' ? '申请人次' : '预约人次'}</div>
            <div class="text-3xl font-bold text-primary mt-1">${appointmentPersons}</div>
            <div class="text-xs text-neutral-400 mt-2">
              <i class="fa fa-users mr-1"></i>统计时段: ${statPeriod}
            </div>
          </div>
        </div>

        <!-- 图表区域 -->
        <div class="mt-6">
          <div class="bg-neutral-50 rounded-xl p-5 border border-neutral-200 h-64">
            <canvas id="appointmentChart"></canvas>
          </div>
        </div>
      </div>
    </div>
  </div>
</main>

<!-- 页脚 -->
<footer class="bg-white border-t border-neutral-200 py-6">
  <div class="container mx-auto px-4 text-center text-neutral-500 text-sm">
    <p>© 2025 公务预约管理系统 | 版权所有</p>
  </div>
</footer>

<!-- Chart.js 库 -->
<script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.8/dist/chart.umd.min.js"></script>

<!-- 页面脚本 -->
<script>
  // 初始化图表
  document.addEventListener('DOMContentLoaded', function() {
    try {
      // 获取后端数据并安全解析为JSON
      const campusData = JSON.parse('${campusData != null ? campusData : "[]"}');
      const departmentData = JSON.parse('${departmentCounts != null ? departmentCounts : "[]"}');

      // 检查数据是否有效
      const hasCampusData = campusData && campusData.length > 0;
      const hasDepartmentData = departmentData && departmentData.length > 0;

      // 根据统计类型选择数据源
      const chartData = hasCampusData ? campusData : hasDepartmentData ? departmentData : [];

      if (chartData.length > 0) {
        initChart(chartData);
      } else {
        showEmptyChartMessage();
      }
    } catch (error) {
      console.error('图表数据解析失败:', error);
      showEmptyChartMessage();
    }

    // 初始化接待人添加按钮功能
    initHostForm();
  });

  function initChart(data) {
    const ctx = document.getElementById('appointmentChart').getContext('2d');

    // 提取标签和数据
    const labels = data.map(item => item.campus || item.department);
    const counts = data.map(item => item.count || 0);

    // 创建图表
    new Chart(ctx, {
      type: 'bar',
      data: {
        labels: labels,
        datasets: [{
          label: '预约次数',
          data: counts,
          backgroundColor: [
            'rgba(22, 93, 255, 0.7)',
            'rgba(54, 211, 153, 0.7)',
            'rgba(248, 114, 114, 0.7)',
            'rgba(156, 39, 176, 0.7)'
          ],
          borderColor: [
            'rgba(22, 93, 255, 1)',
            'rgba(54, 211, 153, 1)',
            'rgba(248, 114, 114, 1)',
            'rgba(156, 39, 176, 1)'
          ],
          borderWidth: 1
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: {
            display: false
          },
          tooltip: {
            backgroundColor: 'rgba(0, 0, 0, 0.7)',
            titleFont: {
              size: 14
            },
            bodyFont: {
              size: 13
            },
            padding: 12,
            displayColors: false
          }
        },
        scales: {
          y: {
            beginAtZero: true,
            grid: {
              color: 'rgba(0, 0, 0, 0.05)'
            }
          },
          x: {
            grid: {
              display: false
            }
          }
        }
      }
    });
  }

  function showEmptyChartMessage() {
    const chartContainer = document.getElementById('appointmentChart').parentElement;
    chartContainer.innerHTML = `
    <div class="flex flex-col items-center justify-center h-full text-neutral-400">
      <i class="fa fa-bar-chart text-4xl mb-3"></i>
      <p>暂无统计数据</p>
    </div>
  `;
  }
</script>
</body>
</html>