package com.university.canteen.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * 登出：使 Session 失效，然后重定向到登录/注册页
 */
@WebServlet(name="LogoutServlet", urlPatterns={"/logout"})
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 获取但不创建新的 session
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        // 重定向回首页（登录注册页）
        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }

    // 如果有人以 POST 方式访问，也同样处理
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
