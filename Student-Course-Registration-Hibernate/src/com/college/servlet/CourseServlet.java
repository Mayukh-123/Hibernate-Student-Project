package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.model.Course;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Comparator;
import java.util.stream.Collectors;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Course> courses = courseDAO.getAllCourses();

            String search = request.getParameter("q");
            String availability = request.getParameter("available");
            String sort = request.getParameter("sort");

            if (search != null && !search.isBlank()) {
                String term = search.trim().toLowerCase(Locale.ROOT);

                courses = courses.stream()
                    .filter(c ->
                        c.getName().toLowerCase(Locale.ROOT).contains(term) ||
                        c.getInstructor().toLowerCase(Locale.ROOT).contains(term) ||
                        c.getDuration().toLowerCase(Locale.ROOT).contains(term))
                    .collect(Collectors.toList());
            }

            if ("yes".equalsIgnoreCase(availability)) {
                courses = courses.stream()
                    .filter(Course::isAvailable)
                    .collect(Collectors.toList());
            }

            if ("seats".equalsIgnoreCase(sort)) {
                courses = courses.stream()
                    .sorted(Comparator.comparingInt(Course::getAvailableSeats)
                                      .reversed())
                    .collect(Collectors.toList());
            } else {
                courses = courses.stream()
                    .sorted(Comparator.comparing(
                        Course::getName,
                        String.CASE_INSENSITIVE_ORDER))
                    .collect(Collectors.toList());
            }

            request.setAttribute("courses", courses);
            request.setAttribute("searchTerm", search);
            request.setAttribute("availableOnly", availability);
            request.getRequestDispatcher("/WEB-INF/views/courses.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            getServletContext().log("Could not load courses.", e);
            request.setAttribute("error",
                "Courses are temporarily unavailable.");
            request.setAttribute("courses", List.of());
            request.getRequestDispatcher("/WEB-INF/views/courses.jsp")
                   .forward(request, response);
        }
    }
}