<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>补卡</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/replace.css"/>
</head>
<body>
<div class="form-container">
    <h2>补卡</h2>

    <c:if test="${not empty errorMsg}">
        <div class="error">${errorMsg}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/replace" method="post">
        <!-- 隐藏旧卡号 -->
        <input type="hidden" name="oldCardNo" value="${info.cardNo}"/>

        <table>
            <tr>
                <td>学号：</td>
                <td><input value="${info.studentID}" disabled/></td>
            </tr>
            <tr>
                <td>姓名：</td>
                <td><input value="${info.studentName}" disabled/></td>
            </tr>
            <tr>
                <td>班级：</td>
                <td><input value="${info.className}" disabled/></td>
            </tr>
            <tr>
                <td>旧卡号：</td>
                <td><input value="${info.cardNo}" disabled/></td>
            </tr>
            <tr>
                <td>新卡号：</td>
                <td><input type="text" name="newCardNo" required/></td>
            </tr>
            <tr class="btn-row">
                <td colspan="2">
                    <button type="submit" class="btn btn-submit">提交补办</button>
                    <a href="${pageContext.request.contextPath}/card_list">
                        <button type="button" class="btn btn-cancel">取消</button>
                    </a>
                </td>
            </tr>
        </table>
    </form>
</div>
</body>
</html>
