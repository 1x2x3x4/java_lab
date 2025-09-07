<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>管理员注册</title>
    <link rel="stylesheet" type="text/css" href="css/auth.css">
</head>
<body>
<div class="box">
    <h2>管理员注册</h2>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <div>
            <label>用户名：</label><br/>
            <input type="text" name="regUsername" required value="${param.regUsername}" style="width:100%"/>
        </div>
        <div>
            <label>密码：</label><br/>
            <input type="password" name="regPassword" required style="width:100%"/>
        </div>
        <div style="color:red; text-align:center;">${regError}</div>
        <div style="color:green; text-align:center;">${regSuccess}</div>
        <div style="text-align:center;">
            <button type="submit">注册</button>
        </div>
    </form>
    <div class="tip">
        已有账号？<a href="${pageContext.request.contextPath}/login.jsp">去登录</a>
    </div>
</div>
</body>
</html>
