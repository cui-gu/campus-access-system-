<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>公务预约查询结果</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .main-container {
            max-width: 900px;
            margin: 30px auto;
            background: white;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.05);
            padding: 30px;
        }
        .welcome-box {
            background: #e3f2fd;
            border-radius: 10px;
            padding: 25px;
            margin-bottom: 30px;
        }
        .history-card {
            border: 1px solid #ebedf0;
            border-radius: 12px;
            margin-bottom: 25px;
            padding: 25px;
        }
        .history-title {
            color: #1a73e8;
            border-bottom: 2px solid #e0e7ff;
            padding-bottom: 10px;
            margin-bottom: 20px;
        }
        .info-row {
            padding: 12px 0;
            border-bottom: 1px dashed #ddd;
        }
        .info-label {
            color: #666;
            font-weight: 500;
            min-width: 180px;
        }
        .status-approved { color: #28a745; }
        .status-pending { color: #ffc107; }
        .status-rejected { color: #dc3545; }
        .back-btn-group {
            margin-top: 40px;
            display: flex;
            justify-content: center;
            gap: 15px;
        }
        .qr-code-container {
            border: 1px dashed #ddd;
            border-radius: 10px;
            padding: 20px;
            margin-top: 20px;
        }
    </style>
</head>
<body>
<div class="main-container">
    <h1 class="text-center mb-4">公务预约查询结果</h1>

    <div class="welcome-box">
        <p class="mb-0 fs-5">欢迎各位莅临我校进行工作指导！</p>
    </div>

    <c:if test="${not empty dName}">
        <div class="mb-4">
            <div class="info-row">
                <span class="info-label">预约人姓名：</span>
                <span>${dName}</span>
            </div>
            <c:if test="${not empty appointments}">
                <div class="info-row">
                    <span class="info-label">历史记录总数：</span>
                    <span>${appointments.size()} 条</span>
                </div>
            </c:if>
        </div>
    </c:if>

    <c:if test="${not empty appointments}">
        <c:forEach items="${appointments}" var="appointment">
            <div class="history-card">
                <h3 class="history-title">预约记录 ${status.count}</h3>

                <div class="info-row">
                    <span class="info-label">联系电话：</span>
                    <span>${appointment.phone}</span>
                </div>

                <div class="info-row">
                    <span class="info-label">访客数量：</span>
                    <span>${appointment.visitorCount}</span>
                </div>

                <div class="info-row">
                    <span class="info-label">预约时间：</span>
                    <span>${DATE_FORMAT.format(appointment.appointmentDate)}</span>
                </div>

                <div class="info-row">
                    <span class="info-label">审核状态：</span>
                    <span class="${appointment.auditStatus == '1' ? 'status-approved' :
                                    appointment.auditStatus == '0' ? 'status-pending' : 'status-rejected'}">
                            ${appointment.auditStatus == '1' ? '已通过' :
                                    appointment.auditStatus == '0' ? '待审核' : '已拒绝'}
                    </span>
                </div>

                <div class="info-row">
                    <span class="info-label">预约状态：</span>
                    <span class="${appointment.valid ? 'text-success' : 'text-danger'}">
                            ${appointment.valid ? '有效预约' : '预约已过期'}
                    </span>
                </div>
                <div class="info-row">
                    <span class="info-label">接待人姓名：</span>
                    <span>${appointment.officialHost}</span>
                </div>

                <div class="info-row">
                    <span class="info-label">接待人联系方式：</span>
                    <span>${appointment.hostPhone}</span>
                </div>

                <!-- 添加二维码显示区域 -->
                <div class="qr-code-container">
                    <h5 class="mb-3">通行二维码
                        <small class="text-muted ms-2">
                            <c:if test="${!appointment.valid}">(已过期)</c:if>
                        </small>
                    </h5>
                    <img src="${appointment.qrCodeBase64}"
                         alt="通行码"
                         class="img-fluid rounded-4 ${appointment.valid ? '' : 'opacity-50'}">
                </div>
            </div>
        </c:forEach>
    </c:if>

    <c:if test="${empty appointments and empty error}">
        <div class="text-center mt-4">
            <p class="text-muted fs-5">该用户暂无公务预约记录</p>
        </div>
    </c:if>

    <c:if test="${not empty error}">
        <div class="alert alert-danger mt-4">
            <i class="bi bi-exclamation-triangle me-2"></i> ${error}
        </div>
    </c:if>

    <div class="back-btn-group">
        <a href="${pageContext.request.contextPath}/user/official_appointment_search.jsp"
           class="btn btn-info">
            <i class="bi bi-search me-2"></i> 返回查询
        </a>
        <a href="${pageContext.request.contextPath}/user/index.jsp"
           class="btn btn-primary">
            <i class="bi bi-house-door me-2"></i> 返回首页
        </a>
    </div>
</div>
</body>
</html>