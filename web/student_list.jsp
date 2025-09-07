<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>学生列表</title>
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
        <!-- 左侧导航 -->
        <aside class="sidebar">
            <nav class="menu">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/card_list">餐卡列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/card_add">新建卡</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge">充值</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume">模拟消费</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge_logs">充值流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume_logs">消费流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/loss_reports">挂失/补卡记录</a></li>
                    <li><a href="${pageContext.request.contextPath}/students" class="active">学生列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/logout">退出登录</a></li>
                </ul>
            </nav>
        </aside>

        <!-- 主区域 -->
        <main class="main" id="main-content">
            <!-- 二级标题 -->
            <h3 class="sub-header">学生列表</h3>

            <div class="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>学号</th>
                        <th>姓名</th>
                        <th>班级</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="s" items="${students}">
                        <tr>
                            <td><c:out value="${s.studentID}"/></td>
                            <td><c:out value="${s.name}"/></td>
                            <td><c:out value="${s.className}"/></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty students}">
                        <tr>
                            <td colspan="3">暂无学生数据</td>
                        </tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</div>
</body>
</html>
