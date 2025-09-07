package com.university.canteen.controller;

import com.university.canteen.dao.CardDAO;
import com.university.canteen.dao.ConsumeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name="ConsumeServlet", urlPatterns={"/consume"})
public class ConsumeServlet extends HttpServlet {
    private final ConsumeDAO dao = new ConsumeDAO();
    private final CardDAO    cardDao = new CardDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 显示消费表单
        req.getRequestDispatcher("/new_consume.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String cardNo   = req.getParameter("cardNo");
        String amountStr= req.getParameter("amount");
        String item     = req.getParameter("item");

        BigDecimal amount;
        try {
            amount = new BigDecimal(amountStr);
        } catch (NumberFormatException e) {
            req.setAttribute("errorMsg", "请输入合法的消费金额");
            req.getRequestDispatcher("/new_consume.jsp").forward(req, resp);
            return;
        }

        // —— 新增：检查卡状态 ——
        if (!cardDao.isActive(cardNo)) {
            req.setAttribute("errorMsg", "此卡不可用，当前状态：" + cardDao.getStatus(cardNo));
            req.getRequestDispatcher("/new_consume.jsp").forward(req, resp);
            return;
        }

        // 1. 查询余额
        BigDecimal balance = dao.queryBalance(cardNo);
        if (balance == null) {
            req.setAttribute("errorMsg", "卡号不存在");
            req.getRequestDispatcher("/new_consume.jsp").forward(req, resp);
            return;
        }

        // 2. 余额判断
        if (balance.compareTo(amount) < 0) {
            req.setAttribute("errorMsg", "余额不足，当前余额：" + balance);
            req.getRequestDispatcher("/new_consume.jsp").forward(req, resp);
            return;
        }

        // 3. 扣减余额 + 写日志
        dao.updateBalance(cardNo, amount);
        dao.insertLog(cardNo, amount, item);

        // 4. Flash 提示
        HttpSession session = req.getSession();
        session.setAttribute("successMsg",
                "消费成功！卡号：" + cardNo + "，金额：" + amount.setScale(2) + "，商品：" + item);

        // 5. 重定向回列表
        resp.sendRedirect(req.getContextPath() + "/card_list");
    }
}
