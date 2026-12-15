package com.school.web;

import com.school.Auth;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String role = req.getParameter("role");
        if (username == null || username.isBlank() || password == null || password.length() < 8
                || !("admin".equals(role) || "teacher".equals(role))) {
            req.setAttribute("error", "Enter a username, a password of at least 8 characters, and a valid role.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }
        try {
            Auth.register(username.trim(), password, role);
            resp.sendRedirect(req.getContextPath() + "/login?registered=1");
        } catch (Exception e) {
            req.setAttribute("error", "Registration failed. The username may already exist.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}
