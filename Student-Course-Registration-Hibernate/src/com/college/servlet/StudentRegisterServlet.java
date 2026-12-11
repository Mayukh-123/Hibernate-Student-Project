package com.college.servlet;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.regex.Pattern;

@WebServlet("/register")
public class StudentRegisterServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/register.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");

        if (isBlank(name) || isBlank(email) ||
            isBlank(password) || isBlank(mobile)) {

            request.setAttribute("error", "All fields are required.");
            doGet(request, response);
            return;
        }

        if (!Pattern.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                             email.trim())) {
            request.setAttribute("error", "Enter a valid email address.");
            doGet(request, response);
            return;
        }

        if (password.length() < 8) {
            request.setAttribute("error",
                "Password must contain at least 8 characters.");
            doGet(request, response);
            return;
        }

        if (!mobile.trim().matches("[0-9]{10,15}")) {
            request.setAttribute("error",
                "Enter a valid mobile number (10–15 digits).");
            doGet(request, response);
            return;
        }

        try {
            Student student = new Student(
                name.trim(),
                email.trim().toLowerCase(),
                password,
                mobile.trim()
            );

            studentDAO.register(student);

            request.setAttribute("success",
                "Registration successful! You can now log in.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                request.setAttribute("error",
                    "This email address is already registered.");
            } else {
                getServletContext().log("Student registration failed.", e);
                request.setAttribute("error",
                    "Registration could not be completed. Please try again.");
            }
            doGet(request, response);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}