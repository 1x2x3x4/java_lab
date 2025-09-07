package com.university.canteen.controller;

import com.university.canteen.dao.CardInfoDAO;
import com.university.entity.CardInfo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="CardListServlet", urlPatterns={"/card_list"})
public class CardListServlet extends HttpServlet {
    private final CardInfoDAO dao = new CardInfoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 1. 取查询参数
        String studentID   = req.getParameter("studentID");
        String cardNo      = req.getParameter("cardNo");
        String studentName = req.getParameter("studentName");

        // 2. 根据是否有过滤条件调用 DAO
        List<CardInfo> cards;
        boolean hasFilter = (studentID   != null && !studentID.trim().isEmpty())
                || (cardNo      != null && !cardNo.trim().isEmpty())
                || (studentName != null && !studentName.trim().isEmpty());

        if (hasFilter) {
            cards = dao.findByCriteria(studentID, cardNo, studentName);
        } else {
            cards = dao.findAll();
        }

        // 3. 结果与回显参数放入 request
        req.setAttribute("cards", cards);
        // （JSP 里用 ${param.xxx} 也可以直接读到 request.getParameter，回显无需额外设置）

        // 4. 转发
        req.getRequestDispatcher("/card_list.jsp")
                .forward(req, resp);
    }
}
