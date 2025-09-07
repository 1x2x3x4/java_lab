package com.university.canteen.controller;

import com.university.canteen.dao.LossReportLogDAO;
import com.university.entity.LossReportLog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="LossReportServlet", urlPatterns={"/loss_reports"})
public class LossReportServlet extends HttpServlet {
    private final LossReportLogDAO dao = new LossReportLogDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<LossReportLog> logs = dao.findAll();
        req.setAttribute("lossLogs", logs);
        req.getRequestDispatcher("/loss_list.jsp").forward(req, resp);
    }
}
