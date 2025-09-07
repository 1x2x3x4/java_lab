package com.university.canteen.controller;

import com.university.canteen.dao.RechargeDAO;
import com.university.entity.Admin;
import com.university.canteen.dao.CardDAO;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name="RechargeServlet", urlPatterns={"/recharge"})
public class RechargeServlet extends HttpServlet {
    private final RechargeDAO dao = new RechargeDAO();
    private final CardDAO     cardDao = new CardDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 显示充值表单
        req.getRequestDispatcher("/recharge.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String cardNo    = req.getParameter("cardNo");
        String amountStr = req.getParameter("amount");
        BigDecimal amount;
        // 从 session 取当前登录的管理员
        HttpSession session = req.getSession();

        // 1. 校验卡号
        if (cardNo == null || cardNo.isEmpty() || !cardDao.exists(cardNo)) {
            req.setAttribute("errorMsg", "卡号不存在，请检查后重试");
            // 回填原值
            req.setAttribute("cardNo", cardNo);
            req.getRequestDispatcher("/recharge.jsp").forward(req, resp);
            return;
        }
        // 2. 校验金额格式与范围
        try {
            amount = new BigDecimal(amountStr);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            req.setAttribute("errorMsg", "请输入大于 0 的合法金额");
            // 回填原值
            req.setAttribute("cardNo",   cardNo);
            req.setAttribute("amount",    amountStr);
            req.getRequestDispatcher("/recharge.jsp").forward(req, resp);
            return;
        }
        // 3. 校验管理员登录状态
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        int adminID = admin.getAdminID();

        // —— 新增：检查卡状态 ——
        if (!cardDao.isActive(cardNo)) {
            req.setAttribute("errorMsg", "此卡不可用，当前状态：" + cardDao.getStatus(cardNo));
            req.setAttribute("cardNo", cardNo);
            req.getRequestDispatcher("/recharge.jsp").forward(req, resp);
            return;
        }

        // 1. 更新余额
        dao.updateBalance(cardNo, amount);
        System.out.println("充值金额: " + amount);
        // 2. 写充值日志
       dao.insertLog(cardNo, adminID, amount);
        // 3. 写 Flash Message
        session.setAttribute("successMsg",
                "充值成功！卡号：" + cardNo + "，金额：" + amount.setScale(2));

        // 4. 重定向回列表
        resp.sendRedirect(req.getContextPath() + "/card_list");
    }
}
