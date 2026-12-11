package com.college.dao;

import com.college.model.Student;
import com.college.util.HibernateUtil;
import com.college.util.PasswordUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.sql.SQLException;
import java.util.List;

public class StudentDAO {
    public int register(Student student) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                student.setPassword(PasswordUtil.hashPassword(student.getPassword()));
                s.persist(student);
                tx.commit();
                return student.getId();
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Student registration failed.", e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public Student authenticate(String email, String password) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Student student = s.createQuery(
                "FROM Student s WHERE s.email = :email", Student.class)
                .setParameter("email", email).uniqueResult();
            if (student != null &&
                PasswordUtil.verifyPassword(password, student.getPassword())) {
                student.setPassword(null);
                return student;
            }
            return null;
        } catch (Exception e) { throw new SQLException("Authentication failed.", e); }
    }

    public Student findById(int id) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Student.class, id);
        } catch (Exception e) { throw new SQLException(e); }
    }

    public List<Student> getAllStudents() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Student ORDER BY id DESC", Student.class).list();
        } catch (Exception e) { throw new SQLException(e); }
    }

    public boolean deleteStudent(int id) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                Student student = s.get(Student.class, id);
                if (student == null) { tx.commit(); return false; }
                s.remove(student);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException(e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }
}
