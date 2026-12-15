package com.school.web;

import com.school.Teacher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/teachers")
public class TeacherServlet extends HttpServlet {
    private boolean authenticated(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getSession(false) == null || req.getSession(false).getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login"); return false;
        }
        return true;
    }
    private boolean admin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!"admin".equals(req.getSession(false).getAttribute("role"))) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Only admins can manage teachers."); return false;
        }
        return true;
    }
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!authenticated(req, resp)) return;
        try {
            req.setAttribute("teachers", Teacher.all());
            req.getRequestDispatcher("/WEB-INF/views/teachers.jsp").forward(req, resp);
        } catch (Exception e) { throw new ServletException("Unable to load teachers", e); }
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!authenticated(req, resp) || !admin(req, resp)) return;
        try {
            String action = req.getParameter("action");
            if ("add".equals(action)) {
                String name = req.getParameter("name");
                if (name == null || name.isBlank()) throw new IllegalArgumentException("Teacher name is required.");
                Teacher.add(name.trim(), req.getParameter("subject"), req.getParameter("email"), req.getParameter("phone"));
            } else if ("delete".equals(action)) {
                Teacher.delete(Integer.parseInt(req.getParameter("id")));
            }
            resp.sendRedirect(req.getContextPath() + "/teachers");
        } catch (Exception e) { throw new ServletException("Teacher operation failed", e); }
    }
}
