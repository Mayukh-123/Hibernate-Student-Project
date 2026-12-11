package com.college.servlet;

import com.college.dao.AdminDAO;
import com.college.model.Admin;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {

    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/admin-login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
            email.isBlank() || password.isBlank()) {

            request.setAttribute("error", "Enter email and password.");
            doGet(request, response);
            return;
        }

        try {
            Admin admin = adminDAO.authenticate(
                email.trim().toLowerCase(), password
            );

            if (admin == null) {
                request.setAttribute("error",
                    "Invalid administrator credentials.");
                doGet(request, response);
                return;
            }

            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);
            request.changeSessionId();

            session.setAttribute("role", "ADMIN");
            session.setAttribute("adminId", admin.getId());
            session.setAttribute("adminName", admin.getName());
            session.setAttribute("adminEmail", admin.getEmail());
            session.setMaxInactiveInterval(20 * 60);

            response.sendRedirect(
                request.getContextPath() + "/admin/dashboard"
            );

        } catch (SQLException e) {
            getServletContext().log("Administrator login failed.", e);
            request.setAttribute("error",
                "Login is temporarily unavailable.");
            doGet(request, response);
        }
    }
}