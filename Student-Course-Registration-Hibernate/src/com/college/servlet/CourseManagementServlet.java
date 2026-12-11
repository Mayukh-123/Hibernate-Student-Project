package com.college.servlet;

import com.college.dao.CourseDAO;
import com.college.model.Course;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/courses")
public class CourseManagementServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        String message;
        String type = "success";

        try {
            String action = request.getParameter("action");

            if ("add".equals(action)) {

                Course course = readCourse(request, false);
                int id = courseDAO.addCourse(course);
                message = "Course added successfully. Course ID: " + id;

            } else if ("update".equals(action)) {

                Course course = readCourse(request, true);

                if (courseDAO.updateCourse(course)) {
                    message = "Course updated successfully.";
                } else {
                    message = "Course not found, or the new seat limit is " +
                              "below the number of existing registrations.";
                    type = "error";
                }

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                if (courseDAO.deleteCourse(id)) {
                    message = "Course deleted successfully.";
                } else {
                    message = "Course not found.";
                    type = "error";
                }

            } else {
                message = "Invalid course management action.";
                type = "error";
            }

        } catch (IllegalArgumentException e) {
            message = "Please enter valid course details.";
            type = "error";

        } catch (SQLException e) {
            getServletContext().log("Course management failed.", e);

            if ("23000".equals(e.getSQLState())) {
                message = "This course cannot be deleted because students " +
                          "are already registered for it.";
            } else {
                message = "Course operation failed. Please try again.";
            }
            type = "error";
        }

        if (session != null) {
            session.setAttribute("flashMessage", message);
            session.setAttribute("flashType", type);
        }

        response.sendRedirect(
            request.getContextPath() + "/admin/dashboard"
        );
    }

    private Course readCourse(HttpServletRequest request, boolean updating) {

        Course course = new Course();

        if (updating) {
            int id = Integer.parseInt(request.getParameter("id"));
            course.setId(id);
        }

        course.setName(request.getParameter("name").trim());
        course.setInstructor(request.getParameter("instructor").trim());
        course.setDuration(request.getParameter("duration").trim());

        int totalSeats = Integer.parseInt(
            request.getParameter("totalSeats")
        );

        course.setTotalSeats(totalSeats);

        // New courses start with all seats available.
        // On updates, CourseDAO adjusts existing availability
        // by the change in total seat capacity.
        course.setAvailableSeats(updating ? 0 : totalSeats);

        return course;
    }
}