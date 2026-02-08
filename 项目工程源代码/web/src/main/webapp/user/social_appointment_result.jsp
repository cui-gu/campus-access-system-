<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>社会预约结果</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        .page-title {
            color: #192a56;
            border-bottom: 3px solid #007bff;
            padding-bottom: 8px;
            margin-bottom: 30px;
        }
        .user-info {
            background: #e9f5ff;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 30px;
        }
        .appointment-card {
            border: 1px solid #e0e0e0;
            border-radius: 12px;
            margin-bottom: 25px;
            padding: 25px;
            transition: box-shadow 0.3s;
        }
        .appointment-card:hover {
            box-shadow: 0 4px 12px rgba(0, 123, 255, 0.1);
        }
        .status-badge {
            padding: 4px 12px;
            border-radius: 20px;
            font-weight: 500;
        }
        .pending { background-color: #fff3cd; color: #ffc107; }
        .approved { background-color: #d4edda; color: #28a745; }
        .rejected { background-color: #ffe6e6; color: #dc3545; }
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
        .no-record {
            color: #6c757d;
            font-size: 1.1rem;
            padding: 30px;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <h2 class="page-title text-center">社会预约查询结果</h2>

    <c:if test="${not empty user}">
        <div class="user-info">
            <h4 class="mb-3">用户：${dName}</h4>
            <c:if test="${appointments.size() > 1}">
                <p class="mb-0"><i class="bi bi-list-check"></i> 共查询到 ${appointments.size()} 条预约记录</p>
            </c:if>
        </div>
    </c:if>

    <c:if test="${not empty appointments}">
        <div class="appointment-list">
            <c:forEach items="${appointments}" var="appointment">
                <div class="appointment-card">
                    <div class="row gx-5 align-items-center">
                        <div class="col-md-6">
                            <div class="mb-3">
                                <strong class="text-muted">姓名：</strong> ${appointment.name}
                            </div>
                            <div class="mb-3">
                                <strong class="text-muted">联系方式：</strong> ${appointment.phone}
                            </div>
                            <div class="mb-3">
                                <strong class="text-muted">进校人数：</strong>
                                <span class="text-primary fw-bold">${appointment.visitorCount}</span> 人
                            </div>
                            <div class="mb-3">
                                <strong class="text-muted">审核状态：</strong>
                                <span class="status-badge ${appointment.auditStatus}">
                                        ${appointment.auditStatus == '0' ? '待审核' :
                                                appointment.auditStatus == '1' ? '已通过' : '已拒绝'}
                                </span>
                            </div>
                            <div class="mb-3">
                                <strong class="text-muted">进校日期：</strong> ${appointment.appointmentDate}
                            </div>
                        </div>
                        <div class="col-md-6">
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
                    </div>
                </div>
            </c:forEach>
        </div>

        <div class="back-btn-group">
            <a href="${pageContext.request.contextPath}/user/social_appointment_search.jsp"
               class="btn btn-info">
                <i class="bi bi-search me-2"></i> 返回查询
            </a>
            <a href="${pageContext.request.contextPath}/user/index.jsp"
               class="btn btn-primary">
                <i class="bi bi-house-door me-2"></i> 返回首页
            </a>
        </div>
    </c:if>

    <c:if test="${empty appointments and empty error}">
        <div class="no-record">
            <i class="bi bi-info-circle text-muted fs-3 mb-2"></i>
            <p>该用户暂无社会预约记录</p>
        </div>
    </c:if>

    <c:if test="${not empty error}">
        <div class="alert alert-danger mt-4">
            <i class="bi bi-exclamation-octagon me-2"></i> ${error}
        </div>
    </c:if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>