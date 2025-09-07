package com.university.canteen.controller;

import com.university.canteen.dao.AdminDAO;
import com.university.canteen.dao.impl.AdminDAOImpl;
import com.university.entity.Admin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * 使用注解将此 Servlet 映射到 /login URL
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    private final AdminDAO adminDao = new AdminDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 防止中文乱码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Admin admin;
        try {
            admin = adminDao.login(username, password);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMsg", "系统异常，请联系管理员！");
            // 跳回 login.jsp
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        if (admin != null) {
            // 登录成功
            HttpSession session = req.getSession();
            session.setAttribute("admin", admin);
            System.out.println("登录成功！");
            // 跳转到卡片列表页面
            // 登录成功后，重定向到 CardListServlet
            resp.sendRedirect(req.getContextPath() + "/card_list");

        } else {
            // 登录失败
            req.setAttribute("errorMsg", "用户名或密码错误");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 直接打开登录页
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}
