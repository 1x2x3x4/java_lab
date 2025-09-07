package com.university.canteen.controller;

import com.university.canteen.dao.CardDAO;
import com.university.canteen.dao.CardInfoDAO;
import com.university.canteen.dao.LossReportDAO;
import com.university.entity.Admin;
import com.university.entity.CardInfo;
import com.university.entity.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="ReplaceServlet", urlPatterns={"/replace"})
public class ReplaceServlet extends HttpServlet {
    private final CardInfoDAO    infoDao  = new CardInfoDAO();
    private final CardDAO        cardDao  = new CardDAO();
    private final LossReportDAO  lossDao  = new LossReportDAO();

    // GET：展示补卡表单
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String cardNo = req.getParameter("cardNo");
        CardInfo info = infoDao.findByCardNo(cardNo);
        req.setAttribute("info", info);
        req.getRequestDispatcher("/new_replace.jsp").forward(req, resp);
    }

    // POST：执行补卡
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String oldCardNo = req.getParameter("oldCardNo");
        String newCardNo = req.getParameter("newCardNo");

        // 查旧卡信息
        CardInfo info = infoDao.findByCardNo(oldCardNo);
        // 1. 先检查新卡号是否已存在
        CardInfo exist = infoDao.findByCardNo(newCardNo);
        if (exist != null) {
            // 新卡号重复，返回表单并提示
            req.setAttribute("info", info);
            req.setAttribute("errorMsg", "新卡号 " + newCardNo + " 已存在，请换一个。");
            req.getRequestDispatcher("/new_replace.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        Admin admin = (Admin)session.getAttribute("admin");
        int adminID = admin.getAdminID();

        // 2. 插入新卡，设置余额继承旧卡
        cardDao.insert(newCardNo, info.getStudentID());
        // 将旧卡余额转给新卡
        cardDao.setBalance(newCardNo, info.getBalance());
        // 3. 标记旧卡为“作废”
        cardDao.updateStatus(oldCardNo, "作废");

        // 4. 写补卡日志
        lossDao.insertReport(oldCardNo, adminID, "补卡", newCardNo);

        // 5. Flash 提示
        session.setAttribute("successMsg", "补卡成功：旧卡 " + oldCardNo + " → 新卡 " + newCardNo);
        resp.sendRedirect(req.getContextPath() + "/card_list");
    }

}
