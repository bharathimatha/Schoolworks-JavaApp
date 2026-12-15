package com.school.web;

import com.school.Student;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private boolean authenticated(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getSession(false) == null || req.getSession(false).getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login"); return false;
        }
        return true;
    }
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!authenticated(req, resp)) return;
        try {
            req.setAttribute("students", Student.all());
            req.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException("Unable to load students", e); }
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!authenticated(req, resp)) return;
        try {
            String action = req.getParameter("action");
            if ("add".equals(action)) {
                String name = req.getParameter("name");
                if (name == null || name.isBlank()) throw new IllegalArgumentException("Student name is required.");
                int age = Integer.parseInt(req.getParameter("age"));
                Student.add(name.trim(), age, req.getParameter("className"), req.getParameter("email"), req.getParameter("phone"));
            } else if ("delete".equals(action)) {
                Student.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (Exception e) {
            throw new ServletException("Student operation failed", e);
        }
    }
}
