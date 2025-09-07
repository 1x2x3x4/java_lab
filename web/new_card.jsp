<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>发新卡</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/card_add.css">
</head>
<body>
<div class="form-container">
    <h2>发新卡</h2>
    <c:if test="${not empty errorMsg}">
        <div class="error">${errorMsg}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/card_add" method="post">
        <table>
            <tr>
                <td>学生姓名：</td>
                <td><input type="text" name="studentName" required/></td>
            </tr>
            <tr>
                <td>班级：</td>
                <td><input type="text" name="className" required/></td>
            </tr>
            <tr>
                <td>卡号：</td>
                <td><input type="text" name="cardNo" required/></td>
            </tr>
            <tr class="btn-row">
                <td colspan="2">
                    <button type="submit" class="btn btn-submit">提交</button>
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
