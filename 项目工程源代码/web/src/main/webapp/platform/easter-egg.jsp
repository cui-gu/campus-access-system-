<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>校园通行码管理系统 - 彩蛋</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css" rel="stylesheet">
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        primary: '#165DFF',
                        secondary: '#4080FF',
                        dept: '#3B82F6',
                        admin: '#10B981',
                        social: '#F59E0B',
                        official: '#8B5CF6',
                        log: '#8B4513',
                        entrance: '#FFB6C1',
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
            /* 轮播弹窗样式 */
            .carousel-popup {
                position: fixed;
                top: 50%;
                left: 50%;
                transform: translate(-50%, -50%) scale(0);
                width: 90vw;
                max-width: 1200px;
                max-height: 90vh; /* 增加最大高度 */
                z-index: 9999;
                opacity: 0;
                transition: all 0.3s ease;
                border-radius: 16px;
                overflow: hidden;
                background: #000;
                box-shadow: 0 20px 50px rgba(0,0,0,0.5);
            }

            .carousel-popup.active {
                transform: translate(-50%, -50%) scale(1);
                opacity: 1;
            }

            .carousel-container {
                position: relative;
                width: 100%;
                height: 100%;
            }

            .carousel-image {
                width: 100%;
                height: 100%;
                object-fit: contain; /* 保持图片比例，不拉伸 */
                display: none;
                transition: opacity 0.5s ease;
                position: relative; /* 确保z-index生效 */
                z-index: 1; /* 图片层级低于按钮 */
            }

            .carousel-image.active {
                display: block;
            }

            /* 增强版轮播控制按钮 */
            .carousel-controls {
                position: absolute;
                top: 50%;
                transform: translateY(-50%);
                color: white;
                font-size: 2.5rem;
                cursor: pointer;
                z-index: 1000; /* 提高按钮层级 */
                padding: 20px; /* 增加点击区域 */
                opacity: 0.7;
                transition: all 0.3s ease;
                background: rgba(0,0,0,0.5); /* 半透明背景 */
                border-radius: 50%; /* 圆形按钮 */
                width: 60px; /* 固定宽度 */
                height: 60px; /* 固定高度 */
                display: flex; /* 居中图标 */
                align-items: center;
                justify-content: center;
            }

            .carousel-controls:hover {
                opacity: 1;
                transform: translateY(-50%) scale(1.1); /* 悬停时放大 */
            }

            .prev-btn {
                left: 20px; /* 左侧距离 */
            }

            .next-btn {
                right: 20px; /* 右侧距离 */
            }

            .dot-container {
                position: absolute;
                bottom: 20px;
                left: 50%;
                transform: translateX(-50%);
                display: flex;
                gap: 8px;
                z-index: 10;
            }

            .dot {
                width: 12px;
                height: 12px;
                background: white;
                border-radius: 50%;
                cursor: pointer;
                transition: all 0.3s ease;
                opacity: 0.7;
            }

            .dot.active {
                background: #165DFF;
                width: 24px;
                opacity: 1;
            }

            /* 背景渐变 */
            .rainbow-bg {
                background: linear-gradient(135deg, #165DFF 0%, #8B5CF6 50%, #10B981 100%);
                background-size: 200% 200%;
                animation: gradientMove 15s ease infinite;
            }

            @keyframes gradientMove {
                0% { background-position: 0% 50%; }
                50% { background-position: 100% 50%; }
                100% { background-position: 0% 50%; }
            }

            /* 旋转动画 */
            .spin-slow {
                animation: spin 20s linear infinite;
            }

            @keyframes spin {
                from { transform: rotateY(0deg); }
                to { transform: rotateY(360deg); }
            }

            /* 浮动动画 */
            .float {
                animation: float 6s ease-in-out infinite;
            }

            @keyframes float {
                0% { transform: translateY(0px); }
                50% { transform: translateY(-20px); }
                100% { transform: translateY(0px); }
            }

            /* 花瓣动画 */
            .petal {
                position: absolute;
                background: white;
                border-radius: 150% 0 150% 0;
                animation: falling linear forwards;
            }

            @keyframes falling {
                0% { transform: translateY(0) rotate(0deg); opacity: 1; }
                100% { transform: translateY(100vh) rotate(360deg); opacity: 0; }
            }
        }
    </style>
</head>
<body class="font-inter min-h-screen flex flex-col rainbow-bg">
<!-- 顶部导航 -->
<header class="bg-white/20 backdrop-blur-md shadow-sm py-4 px-6">
    <div class="max-w-7xl mx-auto flex items-center justify-between">
        <div class="flex items-center">
            <i class="fa-solid fa-cogs text-primary text-xl mr-2"></i>
            <h1 class="text-xl font-bold text-white">校园通行码管理系统</h1>
        </div>
        <div class="flex items-center space-x-4">
            <c:choose>
                <c:when test="${sessionScope.admin != null}">
                    <span class="text-white">欢迎，${sessionScope.adminName}</span>
                    &nbsp;&nbsp;&nbsp;
                    <a href="${pageContext.request.contextPath}/logout.do" class="text-white hover:text-primary transition-colors duration-200">
                        <i class="fa-solid fa-sign-out mr-1"></i>退出登录
                    </a>
                </c:when>
                <c:otherwise>
                    <a href="login.jsp" class="text-white hover:text-primary transition-colors duration-200">
                        <i class="fa-solid fa-sign-in mr-1"></i>登录
                    </a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>

<!-- 主内容 -->
<main class="flex-1 flex flex-col items-center justify-center p-6 relative overflow-hidden">
    <!-- 花瓣容器 -->
    <div id="petals-container" class="absolute inset-0 z-0 pointer-events-none"></div>

    <!-- 3D旋转校园Logo -->
    <div class="relative w-64 h-64 mb-8 perspective-1000">
        <div class="float spin-slow relative w-full h-full transform-style-3d">
            <div class="absolute inset-0 bg-white/10 backdrop-blur-md rounded-full border-4 border-white/30 flex items-center justify-center shadow-2xl">
                <i class="fa-solid fa-graduation-cap text-9xl text-white/90"></i>
            </div>
        </div>
    </div>

    <!-- 彩蛋标题 -->
    <h1 class="text-[clamp(2rem,5vw,4rem)] font-bold text-white mb-4 text-center tracking-wider">
        欢迎来到彩蛋世界
    </h1>

    <!-- 彩蛋信息 -->
    <p class="text-white/90 text-center text-lg max-w-xl mb-8">
        这里是校园通行码管理系统的秘密角落。记录了一位初学者 一路的成长 
    </p>

    <!-- 互动按钮 -->
    <div class="flex flex-wrap justify-center gap-4">
        <a href="${pageContext.request.contextPath}/platform/index.jsp" class="px-6 py-3 bg-white/20 backdrop-blur-md text-white rounded-full hover:bg-white/30 transition-all duration-300 transform hover:scale-105 shadow-lg flex items-center">
            <i class="fa-solid fa-arrow-left mr-2"></i>返回管理平台
        </a>
        <button id="create-particles" class="px-6 py-3 bg-primary/80 backdrop-blur-md text-white rounded-full hover:bg-primary transition-all duration-300 transform hover:scale-105 shadow-lg flex items-center">
            <i class="fa-solid fa-magic mr-2"></i>触发惊喜
        </button>
    </div>
</main>

<!-- 图片轮播弹窗 -->
<div class="carousel-popup" id="carouselPopup">
    <div class="carousel-container">
        <!-- 轮播图片 -->
        <img src="${pageContext.request.contextPath}/images/p1.jpg"  class="carousel-image active">
        <img src="${pageContext.request.contextPath}/images/p2.jpg"  class="carousel-image">
        <img src="${pageContext.request.contextPath}/images/p3.jpg"  class="carousel-image">
        <img src="${pageContext.request.contextPath}/images/p4.jpg"  class="carousel-image">
        <img src="${pageContext.request.contextPath}/images/p5.jpg"  class="carousel-image">
        <img src="${pageContext.request.contextPath}/images/p6.jpg"  class="carousel-image">


        <!-- 左右切换按钮 -->
        <div class="carousel-controls prev-btn" onclick="prevSlide()">
            <i class="fa-solid fa-chevron-left"></i>
        </div>
        <div class="carousel-controls next-btn" onclick="nextSlide()">
            <i class="fa-solid fa-chevron-right"></i>
        </div>

        <!-- 关闭按钮 -->
        <div class="absolute top-4 right-4 text-white text-2xl cursor-pointer z-10 hover:text-primary transition-colors" onclick="toggleCarouselPopup()">
            <i class="fa-solid fa-times"></i>
        </div>

        <!-- 分页点 -->
        <div class="dot-container" id="dotContainer"></div>
    </div>
</div>

<!-- 页脚 -->
<footer class="bg-white/20 backdrop-blur-md py-4 px-6 border-t border-white/10">
    <div class="max-w-7xl mx-auto text-center text-white/70 text-sm">
        <p>© 2025 校园通行码预约管理系统 | 这个彩蛋页面是个惊喜!</p>
    </div>
</footer>

<!-- JavaScript -->
<script>
    let currentSlide = 0;
    const images = document.querySelectorAll('.carousel-image');
    const dotContainer = document.getElementById('dotContainer');
    const popup = document.getElementById('carouselPopup');
    let autoplayInterval;
    let autoplayActive = true;

    // 初始化分页点
    function createDots() {
        images.forEach((_, index) => {
            const dot = document.createElement('div');
            dot.className = 'dot';
            dot.addEventListener('click', () => {
                showSlide(index);
                resetAutoplay();
            });
            dotContainer.appendChild(dot);
        });
        updateDots();
    }

    // 更新分页点状态
    function updateDots() {
        document.querySelectorAll('.dot').forEach((dot, index) => {
            if (index === currentSlide) {
                dot.classList.add('active');
            } else {
                dot.classList.remove('active');
            }
        });
    }

    // 显示指定幻灯片
    function showSlide(index) {
        // 隐藏所有图片
        images.forEach(img => {
            img.classList.remove('active');
            img.style.opacity = '0';
        });

        // 显示当前图片
        currentSlide = index;
        images[currentSlide].classList.add('active');

        // 淡入效果
        setTimeout(() => {
            images[currentSlide].style.opacity = '1';
        }, 50);

        updateDots();
    }

    // 下一张幻灯片
    function nextSlide() {
        currentSlide = (currentSlide + 1) % images.length;
        showSlide(currentSlide);
    }

    // 上一张幻灯片
    function prevSlide() {
        currentSlide = (currentSlide - 1 + images.length) % images.length;
        showSlide(currentSlide);
    }

    // 自动播放控制
    function startAutoplay() {
        if (autoplayActive) {
            stopAutoplay();
            autoplayInterval = setInterval(() => {
                nextSlide();
            }, 5000); // 5秒切换一次
        }
    }

    // 停止自动播放
    function stopAutoplay() {
        clearInterval(autoplayInterval);
    }

    // 重置自动播放计时器
    function resetAutoplay() {
        stopAutoplay();
        startAutoplay();
    }

    // 切换自动播放状态
    function toggleAutoplay() {
        autoplayActive = !autoplayActive;
        if (autoplayActive) {
            startAutoplay();
        } else {
            stopAutoplay();
        }
    }

    // 弹窗控制
    function toggleCarouselPopup() {
        popup.classList.toggle('active');
        if (popup.classList.contains('active')) {
            document.body.style.overflow = 'hidden'; // 防止背景滚动
            startAutoplay();
        } else {
            document.body.style.overflow = ''; // 恢复背景滚动
            stopAutoplay();
            showSlide(0); // 关闭时回到第一张
        }
    }

    // 创建花瓣粒子
    function createParticles(x, y) {
        const petalsContainer = document.getElementById('petals-container');

        // 创建多个花瓣
        for (let i = 0; i < 30; i++) {
            const petal = document.createElement('div');
            petal.className = 'petal';

            // 随机大小
            const size = Math.random() * 10 + 5;

            // 随机颜色
            const colors = ['white', 'rgba(255,255,255,0.8)', 'rgba(255,255,255,0.6)', 'rgba(255,255,255,0.4)'];
            const color = colors[Math.floor(Math.random() * colors.length)];

            // 随机旋转角度
            const rotation = Math.random() * 360;

            // 设置样式
            petal.style.width = `${size}px`;
            petal.style.height = `${size * 2}px`;
            petal.style.background = color;
            petal.style.left = `${x}px`;
            petal.style.top = `${y}px`;
            petal.style.transform = `rotate(${rotation}deg)`;

            // 设置动画
            const duration = Math.random() * 5 + 3;
            const delay = Math.random() * 2;
            petal.style.animation = `falling ${duration}s ease ${delay}s forwards`;

            // 添加到容器
            petalsContainer.appendChild(petal);

            // 动画结束后移除
            setTimeout(() => {
                petal.remove();
            }, (duration + delay) * 1000);
        }
    }

    // 键盘导航
    document.addEventListener('keydown', (e) => {
        if (!popup.classList.contains('active')) return;

        switch(e.key) {
            case 'ArrowLeft':
                prevSlide();
                resetAutoplay();
                break;
            case 'ArrowRight':
                nextSlide();
                resetAutoplay();
                break;
            case 'Escape':
                toggleCarouselPopup();
                break;
            case ' ': // 空格键
                toggleAutoplay();
                break;
        }
    });

    // 页面加载初始化
    window.addEventListener('load', () => {
        createDots(); // 创建分页点

        // 定时背景粒子
        setInterval(() => {
            createParticles(Math.random() * 100 + 'vw', '-50px');
        }, 3000);

        // 响应式调整
        window.addEventListener('resize', () => {
            if (popup.classList.contains('active')) {
                // 重新居中弹窗
                popup.style.transform = `translate(-50%, -50%) scale(1)`;
            }
        });
    });

    // 绑定按钮点击事件
    document.getElementById('create-particles').addEventListener('click', (e) => {
        createParticles(e.clientX, e.clientY); // 触发粒子效果
        toggleCarouselPopup(); // 显示轮播弹窗
    });

    // 点击弹窗背景关闭
    popup.addEventListener('click', (e) => {
        // 优化点击区域判断
        if (e.target === popup || e.target.classList.contains('popup-mask')) {
            toggleCarouselPopup();
        }
    });

    // 鼠标悬停暂停自动播放
    popup.addEventListener('mouseenter', () => {
        autoplayActive = false;
        stopAutoplay();
    });

    popup.addEventListener('mouseleave', () => {
        autoplayActive = true;
        startAutoplay();
    });
</script>
</body>
</html>