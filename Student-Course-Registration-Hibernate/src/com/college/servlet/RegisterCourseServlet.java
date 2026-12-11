package com.college.servlet;
import com.college.dao.RegistrationDAO;
import com.college.util.NotificationClient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register-course")
public class RegisterCourseServlet extends HttpServlet {
    private final RegistrationDAO registrationDAO = new RegistrationDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"STUDENT".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int studentId = (Integer) session.getAttribute("studentId");
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            if (courseId <= 0) throw new NumberFormatException();

            registrationDAO.registerCourse(studentId, courseId);

            try {
                NotificationClient.send("Student " + studentId +
                    " registered for course " + courseId);
            } catch (IOException e) {
                getServletContext().log("TCP notification unavailable; registration succeeded.", e);
            }

            session.setAttribute("flashMessage", "You have successfully registered for the course.");
            session.setAttribute("flashType", "success");
        } catch (NumberFormatException e) {
            session.setAttribute("flashMessage", "Please select a valid course.");
            session.setAttribute("flashType", "error");
        } catch (RegistrationDAO.RegistrationException e) {
            session.setAttribute("flashMessage", e.getMessage());
            session.setAttribute("flashType", "error");
        } catch (SQLException e) {
            getServletContext().log("Course registration failed.", e);
            session.setAttribute("flashMessage", "Registration could not be completed. Please try again.");
            session.setAttribute("flashType", "error");
        }
        response.sendRedirect(request.getContextPath() + "/courses");
    }
}