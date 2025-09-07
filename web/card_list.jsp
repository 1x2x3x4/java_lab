<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>餐卡管理后台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/card_list.css"/>
    <style>
        /* 搜索栏区域的样式优化 */
        .search-section {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
            padding: 15px;
            background: #f8f9fa;
            border-radius: 8px;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
        }

        .action-btn {
            padding: 8px 16px;
            background: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
            transition: background-color 0.3s;
        }

        .action-btn:hover {
            background: #0056b3;
            color: white;
            text-decoration: none;
        }

        .action-btn.success {
            background: #28a745;
        }

        .action-btn.success:hover {
            background: #1e7e34;
        }

        .search-form {
            display: flex;
            gap: 10px;
            align-items: center;
        }

        .search-form input {
            padding: 8px 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }

        .search-form button {
            padding: 8px 16px;
            background: #6c757d;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
        }

        .search-form button:hover {
            background: #545b62;
        }

        /* 错误提示样式 */
        .alert {
            padding: 12px 20px;
            margin-bottom: 15px;
            border: 1px solid transparent;
            border-radius: 4px;
            font-size: 14px;
        }

        .alert-danger {
            color: #721c24;
            background-color: #f8d7da;
            border-color: #f5c6cb;
        }

        .alert-success {
            color: #155724;
            background-color: #d4edda;
            border-color: #c3e6cb;
        }

        .alert-info {
            color: #0c5460;
            background-color: #d1ecf1;
            border-color: #bee5eb;
        }
    </style>
</head>
<body>
<div class="container">
    <header class="header">
        <h2>学校食堂餐卡管理系统</h2>
    </header>

    <div class="body">
        <!-- 左侧菜单 -->
        <aside class="sidebar">
            <nav class="menu">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/card_list" class="active">餐卡列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume">模拟消费</a></li>
                    <li><a href="${pageContext.request.contextPath}/recharge_logs">充值流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/consume_logs">消费流水</a></li>
                    <li><a href="${pageContext.request.contextPath}/loss_reports">挂失/补卡记录</a></li>
                    <li><a href="${pageContext.request.contextPath}/students">学生列表</a></li>
                    <li><a href="${pageContext.request.contextPath}/logout">退出登录</a></li>
                </ul>
            </nav>
        </aside>

        <!-- 右侧主区域 -->
        <main class="main" id="main-content">
            <!-- ====== 初始加载：餐卡列表 ====== -->
            <c:if test="${not empty sessionScope.successMsg}">
                <div class="alert alert-success">${sessionScope.successMsg}</div>
                <c:remove var="successMsg" scope="session"/>
            </c:if>

            <c:if test="${not empty sessionScope.errorMsg}">
                <div class="alert alert-danger">${sessionScope.errorMsg}</div>
                <c:remove var="errorMsg" scope="session"/>
            </c:if>

            <!-- ====== 操作按钮和搜索栏 ====== -->
            <div class="search-section">
                <!-- 左侧操作按钮 -->
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/card_add" class="action-btn ajax-link">+ 新建卡</a>
                    <a href="${pageContext.request.contextPath}/recharge" class="action-btn success ajax-link">💰 充值</a>
                </div>

                <!-- 右侧搜索表单 -->
                <form action="${pageContext.request.contextPath}/card_list" method="get" class="search-form">
                    <input type="text" name="studentID"
                           placeholder="学号" value="${param.studentID}" />
                    <input type="text" name="cardNo"
                           placeholder="卡号" value="${param.cardNo}" />
                    <input type="text" name="studentName"
                           placeholder="姓名" value="${param.studentName}" />
                    <button type="submit">🔍 搜索</button>
                </form>
            </div>

            <!-- ====== 数据表格 ====== -->
            <div class="table-container">
                <table>
                    <thead>
                    <tr>
                        <th>卡号</th><th>学号</th><th>学生姓名</th><th>班级</th><th>余额（元）</th><th>卡状态</th><th>挂失补办</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="c" items="${cards}">
                        <tr>
                            <td><c:out value="${c.cardNo}"/></td>
                            <td><c:out value="${c.studentID}"/></td>
                            <td><c:out value="${c.studentName}"/></td>
                            <td><c:out value="${c.className}"/></td>
                            <td><fmt:formatNumber value="${c.balance}" type="number" maxFractionDigits="2"/></td>
                            <td><c:out value="${c.status}"/></td>
                            <td>
                                <form action="${pageContext.request.contextPath}/loss" method="post">
                                    <input type="hidden" name="cardNo" value="${c.cardNo}"/>
                                    <button type="submit" <c:if test="${c.status!='正常'}">disabled</c:if>>挂失</button>
                                </form>
                                <c:if test="${c.status=='挂失'}">
                                    <form action="${pageContext.request.contextPath}/replace" method="get">
                                        <input type="hidden" name="cardNo" value="${c.cardNo}"/>
                                        <button type="submit">补办</button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty cards}">
                        <tr><td colspan="7">暂无数据</td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</div>

<!-- ====== 脚本：侧边栏 AJAX 动态加载 ====== -->
<script>
    // 处理侧边栏链接的AJAX加载
    function setupAjaxLinks() {
        // 处理侧边栏链接
        document.querySelectorAll('.sidebar .menu a').forEach(link => {
            link.addEventListener('click', async e => {
                // 如果是退出登录链接，让它正常跳转
                if (link.href.includes('/logout')) {
                    return; // 不阻止默认行为，允许正常跳转
                }
                e.preventDefault();
                await loadContent(link.href, link);
            });
        });

        // 处理操作按钮的AJAX加载
        document.querySelectorAll('.ajax-link').forEach(link => {
            link.addEventListener('click', async e => {
                e.preventDefault();
                await loadContent(link.href);
            });
        });
    }

    // 通用的内容加载函数
    async function loadContent(url, menuLink = null) {
        try {
            // 如果是菜单链接，更新高亮状态
            if (menuLink) {
                document.querySelectorAll('.sidebar .menu a').forEach(a => a.classList.remove('active'));
                menuLink.classList.add('active');
            }

            const res = await fetch(url, {
                headers: { 'X-Requested-With': 'XMLHttpRequest' }
            });
            const html = await res.text();

            // 把返回的整页解析成 DOM，从中抽出新的 <main> 内部
            const parser = new DOMParser();
            const doc = parser.parseFromString(html, 'text/html');
            const newMain = doc.querySelector('#main-content');
            if (newMain) {
                document.getElementById('main-content').innerHTML = newMain.innerHTML;
            } else {
                // 如果后端没包 main-content，就把整个 body 换掉
                document.getElementById('main-content').innerHTML = html;
            }

            // 重新绑定事件监听器
            setupAjaxLinks();

            // 可选：更新地址栏，无刷新
            history.pushState(null, '', url);
        } catch(err) {
            console.error('加载失败', err);
        }
    }

    // 初始化
    setupAjaxLinks();

    // 支持浏览器前进后退
    window.addEventListener('popstate', () => {
        const url = location.href;
        const menuLink = document.querySelector(`.sidebar .menu a[href="${url}"]`);
        if (menuLink) {
            loadContent(url, menuLink);
        }
    });
</script>
</body>
</html>