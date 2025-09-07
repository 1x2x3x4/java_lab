<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>卡充值</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/recharge.css">
</head>
<body>
<div class="form-container">
    <h2>卡充值</h2>
    <c:if test="${not empty errorMsg}">
        <div class="error">${errorMsg}</div>
    </c:if>
    <form action="${pageContext.request.contextPath}/recharge" method="post">
        <table>
            <tr>
                <td>卡号：</td>
                <td><input type="text" name="cardNo" required/></td>
            </tr>
            <tr>
                <td>充值金额：</td>
                <td><input type="number" name="amount" step="0.01" required/></td>
            </tr>
            <tr class="btn-row">
                <td colspan="2">
                    <button type="submit" class="btn btn-submit">充值</button>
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
