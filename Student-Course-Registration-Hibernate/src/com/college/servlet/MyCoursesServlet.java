package com.college.servlet;

import com.college.dao.RegistrationDAO;
import com.college.model.Registration;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/my-courses")
public class MyCoursesServlet extends HttpServlet {

    private final RegistrationDAO registrationDAO =
        new RegistrationDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        try {
            int studentId = (Integer) session.getAttribute("studentId");

            List<Registration> registrations =
                registrationDAO.getStudentRegistrations(studentId);

            request.setAttribute("registrations", registrations);

        } catch (SQLException e) {
            getServletContext().log("Could not load student courses.", e);
            request.setAttribute("error",
                "Your registered courses could not be loaded.");
            request.setAttribute("registrations", List.of());
        }

        request.getRequestDispatcher("/WEB-INF/views/mycourses.jsp")
               .forward(request, response);
    }
}