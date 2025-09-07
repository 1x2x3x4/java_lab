package com.university.canteen.controller;

import com.university.canteen.dao.CardDAO;
import com.university.canteen.dao.LossReportDAO;
import com.university.entity.Admin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="LossServlet", urlPatterns={"/loss"})
public class LossServlet extends HttpServlet {
    private final CardDAO cardDao = new CardDAO();
    private final LossReportDAO lossDao = new LossReportDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String cardNo = req.getParameter("cardNo");
        HttpSession session = req.getSession();
        Admin admin = (Admin)session.getAttribute("admin");
        int adminID = admin.getAdminID();

        // 1. 更新卡状态为“挂失”
        cardDao.updateStatus(cardNo, "挂失");
        // 2. 记录挂失日志
        lossDao.insertReport(cardNo, adminID, "挂失", null);

        // 3. Flash 提示
        session.setAttribute("successMsg", "卡号 " + cardNo + " 已挂失");

        resp.sendRedirect(req.getContextPath() + "/card_list");
    }
}
