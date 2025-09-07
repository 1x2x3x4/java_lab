package com.university.canteen.controller;

import com.university.canteen.dao.ConsumeLogDAO;
import com.university.entity.ConsumeLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="ConsumeLogServlet", urlPatterns={"/consume_logs"})
public class ConsumeLogServlet extends HttpServlet {
    private final ConsumeLogDAO dao = new ConsumeLogDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<ConsumeLog> logs = dao.findAll();
        req.setAttribute("logs", logs);
        req.getRequestDispatcher("/consume_list.jsp").forward(req, resp);
    }
}
