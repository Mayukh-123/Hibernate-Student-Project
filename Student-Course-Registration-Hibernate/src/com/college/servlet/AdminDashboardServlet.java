package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.dao.RegistrationDAO;
import com.college.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();
    private final RegistrationDAO registrationDAO = new RegistrationDAO();
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute("courses", courseDAO.getAllCourses());
            request.setAttribute("students", studentDAO.getAllStudents());
            request.setAttribute("registrations",
                registrationDAO.getAllRegistrations());
            request.setAttribute("report", courseDAO.getCourseWiseReport());

        } catch (SQLException e) {
            getServletContext().log("Admin dashboard loading failed.", e);
            request.setAttribute("error",
                "Some dashboard information could not be loaded.");
        }

        request.getRequestDispatcher(
            "/WEB-INF/views/admin/dashboard.jsp"
        ).forward(request, response);
    }
}