<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>查询失败</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body { background-color: #f9f9f9; }
    .error-container {
      max-width: 600px;
      margin: 80px auto;
      padding: 40px 30px;
      background: white;
      border-radius: 15px;
      box-shadow: 0 4px 16px rgba(0,0,0,0.06);
    }
    .error-icon {
      font-size: 64px;
      color: #ff4d4f;
      margin-bottom: 20px;
    }
    h1 {
      color: #333;
      font-size: 24px;
      margin-bottom: 15px;
    }
    .error-message {
      color: #666;
      font-size: 16px;
      margin-bottom: 30px;
    }
    .error-details {
      color: #999;
      font-size: 14px;
      margin-bottom: 30px;
    }
    .back-btn {
      padding: 12px 30px;
      font-size: 16px;
      transition: all 0.3s;
    }
    .footer {
      margin-top: 50px;
      color: #999;
      font-size: 14px;
    }
  </style>
</head>
<body>
<div class="error-container text-center">
  <i class="bi bi-exclamation-triangle error-icon"></i>
  <h1>查询失败</h1>
  <div class="error-message">抱歉，未能找到您的预约信息。</div>

  <c:if test="${not empty error}">
    <div class="error-details">
      错误详情：${error}
    </div>
  </c:if>

  <a href="${pageContext.request.contextPath}/user/index.jsp"
     class="btn btn-primary btn-lg">
    <i class="bi bi-arrow-left me-2"></i> 返回首页
  </a>

  <div class="footer mt-5">
    如有疑问，请联系管理员：<a href="mailto:support@example.com" class="text-decoration-none text-muted">support@example.com</a>
  </div>
</div>
</body>
</html>