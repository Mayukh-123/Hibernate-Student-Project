package com.college.dao;

import com.college.model.Course;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.sql.SQLException;
import java.util.*;

public class CourseDAO {
    private void validate(Course c) {
        if (c == null || c.getName() == null || c.getName().isBlank()
            || c.getInstructor() == null || c.getInstructor().isBlank()
            || c.getDuration() == null || c.getDuration().isBlank()
            || c.getTotalSeats() <= 0) {
            throw new IllegalArgumentException("Enter valid course details and seat count.");
        }
    }

    public int addCourse(Course c) throws SQLException {
        validate(c);
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                c.setAvailableSeats(c.getTotalSeats());
                s.persist(c);
                tx.commit();
                return c.getId();
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Could not add course.", e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public boolean updateCourse(Course updated) throws SQLException {
        validate(updated);
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                Course current = s.get(Course.class, updated.getId());
                if (current == null) { tx.commit(); return false; }
                int occupied = current.getTotalSeats() - current.getAvailableSeats();
                if (updated.getTotalSeats() < occupied)
                    throw new IllegalArgumentException("Total seats cannot be below occupied seats.");
                current.setName(updated.getName());
                current.setInstructor(updated.getInstructor());
                current.setDuration(updated.getDuration());
                current.setTotalSeats(updated.getTotalSeats());
                current.setAvailableSeats(updated.getTotalSeats() - occupied);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Could not update course.", e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public boolean deleteCourse(int id) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                Course c = s.get(Course.class, id);
                if (c == null) { tx.commit(); return false; }
                s.remove(c);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Could not delete course. It may have registrations.", e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public Course getCourseById(int id) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Course.class, id);
        } catch (Exception e) { throw new SQLException(e); }
    }

    public List<Course> getAllCourses() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Course c ORDER BY c.name", Course.class).list();
        } catch (Exception e) { throw new SQLException(e); }
    }

    public List<Course> getAvailableCourses() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                "FROM Course c WHERE c.availableSeats > 0 ORDER BY c.name",
                Course.class).list();
        } catch (Exception e) { throw new SQLException(e); }
    }

    public List<Map<String, Object>> getCourseWiseReport() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> rows = s.createQuery(
                "SELECT c.id, c.name, c.instructor, c.totalSeats, " +
                "c.availableSeats, COUNT(r.id) FROM Course c " +
                "LEFT JOIN c.registrations r GROUP BY c.id, c.name, " +
                "c.instructor, c.totalSeats, c.availableSeats ORDER BY c.name",
                Object[].class).list();

            List<Map<String, Object>> result = new ArrayList<>();
            for (Object[] row : rows) {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", row[0]);
                item.put("name", row[1]);
                item.put("instructor", row[2]);
                item.put("totalSeats", row[3]);
                item.put("availableSeats", row[4]);
                item.put("registeredCount", row[5]);
                result.add(item);
            }
            return result;
        } catch (Exception e) { throw new SQLException(e); }
    }
}
