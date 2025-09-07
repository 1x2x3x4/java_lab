package com.university.canteen.controller;

import com.university.canteen.dao.StudentDAO;
import com.university.entity.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="StudentServlet", urlPatterns={"/students"})
public class StudentServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Student> students = dao.findAll();
        req.setAttribute("students", students);
        req.getRequestDispatcher("/student_list.jsp").forward(req, resp);
    }
}
