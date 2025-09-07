package com.university.canteen.controller;

import com.university.canteen.dao.RechargeLogDAO;
import com.university.entity.RechargeLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="RechargeLogServlet", urlPatterns={"/recharge_logs"})
public class RechargeLogServlet extends HttpServlet {
    private final RechargeLogDAO dao = new RechargeLogDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<RechargeLog> logs = dao.findAll();
        req.setAttribute("logs", logs);
        req.getRequestDispatcher("/recharge_list.jsp").forward(req, resp);
    }
}
