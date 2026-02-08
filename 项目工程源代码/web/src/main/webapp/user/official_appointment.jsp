<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>公务来访通行码预约</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <script src="https://cdn.tailwindcss.com"></script>
    <script src="${pageContext.request.contextPath}/user/js/javascript.js"></script>
    <link href="https://cdn.jsdelivr.net/npm/font-awesome@4.7.0/css/font-awesome.min.css" rel="stylesheet">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        secondary: '#36CFC9',
                        warning: '#FF7D00',
                        info: '#1890FF',
                        success: '#52C41A',
                        danger: '#FF4D4F',
                        neutral: {
                            100: '#F5F7FA',
                            200: '#E5E6EB',
                            300: '#C9CDD4',
                            400: '#86909C',
                            500: '#4E5969',
                            600: '#272E3B',
                            700: '#1D2129',
                        }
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
            @layer utilities {
                .input-focus {
                    @apply focus:ring-2 focus:ring-primary/30 focus:border-primary;
                }
            }
            .form-shadow {
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
            }
            .card-hover {
                transition: all 0.2s ease-in-out;
            }
            .card-hover:hover {
                transform: translateY(-2px);
                box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
            }
            .input-focus {
                @apply focus:ring-2 focus:ring-primary/30 focus:border-primary;
            }
            .section-title {
                @apply text-lg font-semibold text-neutral-700 mb-3 flex items-center;
            }
            .section-title i {
                @apply mr-2 text-primary;
            }
        }
    </style>
    <!-- 在原有代码的基础上添加以下JavaScript代码 -->
</head>
<body class="bg-neutral-100 font-inter text-neutral-700 min-h-screen">
<header class="bg-white shadow-sm sticky top-0 z-10">
    <div class="container mx-auto px-4 py-3 flex justify-between items-center">
        <div class="flex items-center space-x-2">
            <i class="fa fa-building-o text-primary text-2xl"></i>
            <span class="text-xl font-semibold text-primary">校园访客预约系统</span>
        </div>
        <nav>
            <ul class="flex space-x-6">
                <li><a href="${pageContext.request.contextPath}/user/index.jsp" class="text-neutral-500 hover:text-primary transition-colors">首页</a></li>
                <li><a href="social_appointment.jsp" class="text-neutral-500 hover:text-primary transition-colors">社会预约</a></li>
                <li><a href="official_appointment.jsp" class="text-primary font-medium">公务预约</a></li>
                <li><a href="social_appointment_search.jsp" class="text-neutral-500 hover:text-primary transition-colors">预约查询</a></li>
            </ul>
        </nav>
    </div>
</header>

<main class="container mx-auto px-4 py-8">
    <div class="text-center mb-8">
        <h1 class="text-[clamp(1.5rem,3vw,2.5rem)] font-bold text-neutral-800 mb-2">公务来访通行码预约</h1>
        <p class="text-neutral-500 max-width-md mx-auto">请填写以下信息完成预约申请，审核通过后将显示接待人相关信息</p>
    </div>

    <form id="appointmentForm" action="${pageContext.request.contextPath}/officialAppointment.do" method="post"
          class="bg-white rounded-xl p-6 md:p-8 form-shadow">
        <input type="hidden" name="userType" value="official">
        <input type="hidden" name="visitorCount" id="visitorCount" value="1">

        <div class="mb-6 border border-neutral-200 rounded-lg overflow-hidden">
            <div class="bg-primary text-white p-4 flex items-center">
                <i class="fa fa-user-circle mr-2"></i>
                <h2 class="font-semibold">基本信息</h2>
            </div>
            <div class="p-4 md:p-6 space-y-4">
                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">预约校区</label>
                    <div class="md:col-span-9 flex flex-wrap gap-4">
                        <label class="flex items-center space-x-2 cursor-pointer">
                            <input type="radio" name="campus" value="朝晖校区" checked
                                   class="w-4 h-4 text-primary focus:ring-primary">
                            <span>朝晖校区</span>
                        </label>
                        <label class="flex items-center space-x-2 cursor-pointer">
                            <input type="radio" name="campus" value="屏峰校区"
                                   class="w-4 h-4 text-primary focus:ring-primary">
                            <span>屏峰校区</span>
                        </label>
                        <label class="flex items-center space-x-2 cursor-pointer">
                            <input type="radio" name="campus" value="莫干山校区"
                                   class="w-4 h-4 text-primary focus:ring-primary">
                            <span>莫干山校区</span>
                        </label>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">预约日期</label>
                    <div class="md:col-span-9">
                        <input type="date" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="appointmentDate" required>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">进校时间</label>
                    <div class="md:col-span-9">
                        <input type="time" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="entryTime" required>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">所在单位</label>
                    <div class="md:col-span-9">
                        <input type="text" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="unit" required>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">姓名</label>
                    <div class="md:col-span-9">
                        <input type="text" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="applicantName" required>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">身份证号</label>
                    <div class="md:col-span-9">
                        <input type="text" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="idCard" required>
                        <small class="text-danger text-sm mt-1 hidden id-card-error">请输入有效的18位身份证号码</small>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">手机号</label>
                    <div class="md:col-span-9">
                        <input type="tel" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="phone" required>
                        <small class="text-danger text-sm mt-1 hidden phone-error">请输入有效的11位手机号码</small>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">交通方式</label>
                    <div class="md:col-span-9">
                        <select class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                                name="transport">
                            <option value="步行">步行</option>
                            <option value="自驾">自驾</option>
                            <option value="公共交通">公共交通</option>
                        </select>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">车牌号(选填)</label>
                    <div class="md:col-span-9">
                        <input type="text" class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                               name="vehicleInfo">
                    </div>
                </div>
            </div>
        </div>

        <div class="mb-6 border border-neutral-200 rounded-lg overflow-hidden">
            <div class="bg-warning text-white p-4 flex items-center">
                <i class="fa fa-briefcase mr-2"></i>
                <h2 class="font-semibold">公务访问信息</h2>
            </div>
            <div class="p-4 md:p-6 space-y-4">
                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-center">
                    <label class="md:col-span-3 text-neutral-600 font-medium">访问部门</label>
                    <div class="md:col-span-9">
                        <select class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                                name="officialDepartment" required id="officialDepartment">
                            <option value="" disabled selected>请选择部门</option>
                            <c:if test="${not empty departmentNames}">
                                <c:forEach items="${departmentNames}" var="deptName">
                                    <option value="${deptName}">${deptName}</option>
                                </c:forEach>
                            </c:if>
                        </select>
                    </div>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-12 gap-4 items-start">
                    <label class="md:col-span-3 text-neutral-600 font-medium pt-2">来访事由</label>
                    <div class="md:col-span-9">
                            <textarea class="w-full px-4 py-2 border border-neutral-300 rounded-lg input-focus"
                                      name="officialReason" rows="3" required></textarea>
                    </div>
                </div>
            </div>
        </div>

        <!-- 随行人员模块修改部分 -->
        <div class="mb-6 border border-neutral-200 rounded-lg overflow-hidden">
            <div class="bg-info text-white p-4 flex items-center justify-between">
                <div class="flex items-center">
                    <i class="fa fa-users mr-2"></i>
                    <h2 class="font-semibold">随行人员(选填)</h2>
                </div>
                <span id="companionCountDisplay" class="text-sm bg-white/20 px-3 py-1 rounded-full">
            当前随行人员数量: 0（总人数: 1）
        </span>
            </div>
            <div class="p-4 md:p-6" id="companionsContainer">
                <!-- 动态生成的随行人员表单将插入此处 -->
            </div>
            <div class="px-4 md:px-6 pb-4">
                <button type="button" id="addCompanion"
                        class="flex items-center text-info hover:text-info/80 transition-colors">
                    <i class="fa fa-plus-circle mr-2"></i> 添加随行人员
                </button>
            </div>
        </div>

        <div class="text-center mt-8">
            <button type="submit"
                    class="bg-primary hover:bg-primary/90 text-white font-medium px-8 py-3 rounded-lg transition-all duration-200 transform hover:scale-105 shadow-lg hover:shadow-xl">
                <i class="fa fa-paper-plane mr-2"></i> 提交预约
            </button>
        </div>
    </form>
</main>
<script>
    // 身份证号码验证正则表达式
    function validateIdCard(idCard) {
        const reg = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/;
        return reg.test(idCard);
    }

    // 手机号验证正则表达式
    function validatePhone(phone) {
        const reg = /^1[3-9]\d{9}$/;
        return reg.test(phone);
    }

    // 表单提交前验证
    document.addEventListener('DOMContentLoaded', function() {
        const appointmentForm = document.getElementById('appointmentForm');
        if (appointmentForm) {
            appointmentForm.addEventListener('submit', function(e) {
                const idCard = document.querySelector('input[name="idCard"]').value.trim();
                const phone = document.querySelector('input[name="phone"]').value.trim();
                let isValid = true;

                if (!validateIdCard(idCard)) {
                    document.querySelector('.id-card-error').classList.remove('hidden');
                    isValid = false;
                } else {
                    document.querySelector('.id-card-error').classList.add('hidden');
                }

                if (!validatePhone(phone)) {
                    document.querySelector('.phone-error').classList.remove('hidden');
                    isValid = false;
                } else {
                    document.querySelector('.phone-error').classList.add('hidden');
                }

                if (!isValid) {
                    e.preventDefault();
                }
            });

            // 实时验证身份证
            const idCardInput = document.querySelector('input[name="idCard"]');
            if (idCardInput) {
                idCardInput.addEventListener('input', function() {
                    const idCard = this.value.trim();
                    if (idCard && !validateIdCard(idCard)) {
                        document.querySelector('.id-card-error').classList.remove('hidden');
                    } else {
                        document.querySelector('.id-card-error').classList.add('hidden');
                    }
                });
            }

            // 实时验证手机号
            const phoneInput = document.querySelector('input[name="phone"]');
            if (phoneInput) {
                phoneInput.addEventListener('input', function() {
                    const phone = this.value.trim();
                    if (phone && !validatePhone(phone)) {
                        document.querySelector('.phone-error').classList.remove('hidden');
                    } else {
                        document.querySelector('.phone-error').classList.add('hidden');
                    }
                });
            }
        }
    });
</script>
<footer class="bg-white py-6 mt-12 border-t border-neutral-200">
    <div class="container mx-auto px-4 text-center text-neutral-500 text-sm">
        <p>© 2023 校园通行预约系统 | 技术支持：<a href="mailto:support@example.com" class="text-primary hover:underline">support@example.com</a></p>
    </div>
</footer>