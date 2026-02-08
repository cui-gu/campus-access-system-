<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>权限不足</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; }
        .error-container { max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        .error-icon { font-size: 60px; color: #ff6666; margin-bottom: 20px; }
        h2 { color: #333; }
        p { color: #666; margin-bottom: 20px; }
        a { color: #165DFF; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-icon">
            <i class="fa-solid fa-lock"></i>
        </div>
        <h2>权限不足</h2>
        <p>${errorMsg}</p>
        <a href="${pageContext.request.contextPath}/platform/index.jsp">返回上一页</a>
    </div>
</body>
</html>    