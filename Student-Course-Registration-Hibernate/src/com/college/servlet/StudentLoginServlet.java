package com.college.servlet;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class StudentLoginServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/login.jsp")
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

            request.setAttribute("error", "Email and password are required.");
            doGet(request, response);
            return;
        }

        try {
            Student student = studentDAO.authenticate(
                email.trim().toLowerCase(), password
            );

            if (student == null) {
                request.setAttribute("error",
                    "Invalid email or password.");
                doGet(request, response);
                return;
            }

            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);
            request.changeSessionId();

            session.setAttribute("role", "STUDENT");
            session.setAttribute("studentId", student.getId());
            session.setAttribute("studentName", student.getName());
            session.setAttribute("studentEmail", student.getEmail());
            session.setMaxInactiveInterval(20 * 60);

            response.sendRedirect(
                request.getContextPath() + "/courses"
            );

        } catch (SQLException e) {
            getServletContext().log("Student login failed.", e);
            request.setAttribute("error",
                "Login is temporarily unavailable.");
            doGet(request, response);
        }
    }
}