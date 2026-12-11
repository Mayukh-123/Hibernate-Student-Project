package com.college.dao;

import com.college.model.*;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.LockModeType;
import java.sql.SQLException;
import java.util.List;

public class RegistrationDAO {
    public static class RegistrationException extends Exception {
        public RegistrationException(String message) { super(message); }
    }

    public int registerCourse(int studentId, int courseId)
            throws SQLException, RegistrationException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                Student student = s.get(Student.class, studentId);
                if (student == null)
                    throw new RegistrationException("Student account was not found.");

                Course course = s.find(Course.class, courseId,
                                       LockModeType.PESSIMISTIC_WRITE);
                if (course == null)
                    throw new RegistrationException("Course was not found.");

                Long existing = s.createQuery(
                    "SELECT COUNT(r.id) FROM Registration r " +
                    "WHERE r.student.id = :sid AND r.course.id = :cid",
                    Long.class)
                    .setParameter("sid", studentId)
                    .setParameter("cid", courseId)
                    .uniqueResult();

                if (existing != null && existing > 0)
                    throw new RegistrationException("You are already registered for this course.");

                if (course.getAvailableSeats() <= 0)
                    throw new RegistrationException("No seats are currently available.");

                course.setAvailableSeats(course.getAvailableSeats() - 1);
                Registration registration = new Registration(student, course);
                s.persist(registration);
                s.flush();
                s.refresh(registration);
                int id = registration.getId();
                tx.commit();
                return id;
            } catch (RegistrationException e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Course registration failed.", e);
            }
        } catch (RegistrationException | SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public List<Registration> getStudentRegistrations(int studentId) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                "SELECT r FROM Registration r JOIN FETCH r.course " +
                "WHERE r.student.id = :sid ORDER BY r.registrationDate DESC",
                Registration.class)
                .setParameter("sid", studentId).list();
        } catch (Exception e) { throw new SQLException(e); }
    }

    public List<Registration> getAllRegistrations() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                "SELECT r FROM Registration r JOIN FETCH r.course " +
                "JOIN FETCH r.student ORDER BY r.registrationDate DESC",
                Registration.class).list();
        } catch (Exception e) { throw new SQLException(e); }
    }
}
