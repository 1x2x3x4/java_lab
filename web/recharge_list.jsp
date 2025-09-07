<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"    uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>充值流水列表</title>
    <!-- 引入和餐卡列表相同的样式 -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/card_list.css"/>
</head>
<body>
<div class="container">
    <!-- 顶栏共用 -->
    <header class="header">
        <h2>高校食堂餐卡管理后台</h2>
    </header>

    <div class="body">
        <!-- 左侧菜单共用 -->
        <aside class="sidebar">
            <nav class="menu">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/card_list">餐卡列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/card_add">新建卡</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge">充值</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume">模拟消费</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge_logs" class="active">充值流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume_logs">消费流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/loss_reports">挂失/补卡记录</a></li>
                    <li><a href="${pageContext.request.contextPath}/students">学生列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/logout">退出登录</a></li>
                </ul>
            </nav>
        </aside>

        <!-- 右侧主区域 -->
        <main class="main" id="main-content">
            <!-- 二级标题 -->
            <h3 class="sub-header">充值流水列表</h3>

            <div class="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>流水ID</th>
                        <th>卡号</th>
                        <th>充值金额</th>
                        <th>充值时间</th>
                        <th>管理员帐号</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="log" items="${logs}">
                        <tr>
                            <td><c:out value="${log.rechargeID}"/></td>
                            <td><c:out value="${log.cardNo}"/></td>
                            <td><fmt:formatNumber value="${log.amount}" type="number" maxFractionDigits="2"/></td>
                            <td><fmt:formatDate   value="${log.rechargeTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                            <td><c:out value="${log.adminName}"/></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty logs}">
                        <tr><td colspan="5">暂无充值流水</td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</div>
</body>
</html>
