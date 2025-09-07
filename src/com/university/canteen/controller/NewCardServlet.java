package com.university.canteen.controller;

import com.university.canteen.dao.CardDAO;
import com.university.canteen.dao.StudentDAO;
import com.university.entity.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="NewCardServlet", urlPatterns={"/card_add"})
public class NewCardServlet extends HttpServlet {
    private final StudentDAO studentDao = new StudentDAO();
    private final CardDAO    cardDao    = new CardDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 访问 /card_add 显示表单
        req.getRequestDispatcher("/new_card.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String name      = req.getParameter("studentName");
        String className = req.getParameter("className");
        String cardNo    = req.getParameter("cardNo");

        // —— 先检测卡号是否已存在 ——
        if (cardDao.exists(cardNo)) {
            // 回填表单原值，给出错误提示
            req.setAttribute("studentName", name);
            req.setAttribute("className", className);
            req.setAttribute("cardNo", cardNo);
            req.setAttribute("errorMsg", "卡号 " + cardNo + " 已存在，请换一个再试。");
            req.getRequestDispatcher("/new_card.jsp").forward(req, resp);
            return;
        }


        // 1. 查学生
        Student stu = studentDao.findByNameAndClass(name, className);
        int studentID;
        if (stu == null) {
            // 不存在就插入
            studentDao.insert(name, className);
            // 拿到自增 ID
            Object id = studentDao.queryScalar("SELECT LAST_INSERT_ID()");
            studentID = ((Number)id).intValue();
        } else {
            studentID = stu.getStudentID();
        }

        // 2. 插入新卡
        cardDao.insert(cardNo, studentID);
        // 3. 显示成功信息
        HttpSession session = req.getSession();
        session.setAttribute("successMsg", "新卡发放成功！卡号：" + cardNo);
        // 4. 插入完跳回列表
        resp.sendRedirect(req.getContextPath() + "/card_list");
    }
}
