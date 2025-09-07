<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>挂失/补卡记录</title>
    <!-- 引入统一样式 -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/card_list.css"/>
</head>
<body>
<div class="container">
    <!-- 顶栏 -->
    <header class="header">
        <h2>高校食堂餐卡管理后台</h2>
    </header>

    <div class="body">
        <!-- 左侧菜单 -->
        <aside class="sidebar">
            <nav class="menu">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/card_list">餐卡列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/card_add">新建卡</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge">充值</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume">模拟消费</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge_logs">充值流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume_logs">消费流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/loss_reports"
                           class="active">挂失/补卡记录</a></li>
                    <li><a href="${pageContext.request.contextPath}/students">学生列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/logout">退出登录</a></li>
                </ul>
            </nav>
        </aside>

        <!-- 主区域 -->
        <main class="main" id="main-content">
            <!-- 二级标题 -->
            <h3 class="sub-header">挂失 / 补卡记录</h3>

            <div class="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>记录ID</th>
                        <th>卡号</th>
                        <th>操作类型</th>
                        <th>新卡号</th>
                        <th>操作时间</th>
                        <th>管理员ID</th>
                        <th>管理员帐号</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="log" items="${lossLogs}">
                        <tr>
                            <td><c:out value="${log.reportID}"/></td>
                            <td><c:out value="${log.cardNo}"/></td>
                            <td><c:out value="${log.reportType}"/></td>
                            <td><c:out value="${log.newCardNo}"/></td>
                            <td>
                                <fmt:formatDate value="${log.reportTime}"
                                                pattern="yyyy-MM-dd HH:mm:ss"/>
                            </td>
                            <td><c:out value="${log.adminID}"/></td>
                            <td><c:out value="${log.adminName}"/></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty lossLogs}">
                        <tr><td colspan="7">暂无挂失/补卡记录</td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</div>
</body>
</html>
