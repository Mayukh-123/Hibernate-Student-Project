package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.model.Course;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/api/course-seats")
public class SeatAvailabilityServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");

        try {
            int courseId = Integer.parseInt(
                request.getParameter("courseId")
            );

            Course course = courseDAO.getCourseById(courseId);

            if (course == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(
                    "{\"error\":\"Course not found\"}"
                );
                return;
            }

            response.getWriter().write(
                "{\"courseId\":" + courseId +
                ",\"availableSeats\":" + course.getAvailableSeats() +
                ",\"available\":" + course.isAvailable() + "}"
            );

        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(
                "{\"error\":\"Invalid course ID\"}"
            );

        } catch (SQLException e) {
            getServletContext().log("Seat availability check failed.", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(
                "{\"error\":\"Unable to check seat availability\"}"
            );
        }
    }
}