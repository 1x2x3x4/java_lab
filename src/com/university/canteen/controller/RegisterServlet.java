package com.university.canteen.controller;

import com.university.canteen.dao.BasicDAO;
import com.university.canteen.util.SecurityUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="RegisterServlet", urlPatterns={"/register"})
public class RegisterServlet extends HttpServlet {
    // 用 BasicDAO<Object> 来执行通用的 update 和 queryScalar
    private final BasicDAO<Object> dao = new BasicDAO<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("regUsername");
        String password = req.getParameter("regPassword");

        // 1. 检查用户名是否已存在
        Object cnt = dao.queryScalar(
                "SELECT COUNT(*) FROM Admin WHERE LoginName = ?", username);
        long exists = ((Number)cnt).longValue();
        if (exists > 0) {
            req.setAttribute("regError", "用户名已被注册，请换一个");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        // 2. 对密码做 SHA-256 哈希（不使用盐）
        String hash = SecurityUtil.sha256(password, "");

        // 3. 插入新管理员
        dao.update(
                "INSERT INTO Admin(LoginName, PasswordHash) VALUES(?, ?)",
                username, hash);

        // 4. 注册成功，给个提示
        req.setAttribute("regSuccess", "注册成功，请登录");
        // 保留用户名输入
        req.setAttribute("regUsername", username);

        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}
