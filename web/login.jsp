<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>管理员登录</title>
    <link rel="stylesheet" type="text/css" href="css/auth.css">
</head>
<body>
<div class="box">
    <h2>管理员登录</h2>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div>
            <label>用户名：</label><br/>
            <input type="text" name="username" required value="${param.username}" style="width:100%"/>
        </div>
        <div>
            <label>密码：</label><br/>
            <input type="password" name="password" required style="width:100%"/>
        </div>
        <div style="color:red; text-align:center;">${errorMsg}</div>
        <div style="text-align:center;">
            <button type="submit">登录</button>
        </div>
    </form>
    <div class="tip">
        还没有账号？<a href="${pageContext.request.contextPath}/register.jsp">立即注册</a>
    </div>
</div>
</body>
</html>
