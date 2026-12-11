package com.college.dao;

import com.college.model.Admin;
import com.college.util.HibernateUtil;
import com.college.util.PasswordUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.sql.SQLException;

public class AdminDAO {
    public boolean hasAnyAdmin() throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT COUNT(a.id) FROM Admin a", Long.class)
                    .uniqueResult() > 0;
        } catch (Exception e) { throw new SQLException(e); }
    }

    public int createAdmin(Admin admin) throws SQLException {
        if (admin == null || admin.getName() == null || admin.getName().isBlank()
            || admin.getEmail() == null || admin.getEmail().isBlank()
            || admin.getPassword() == null || admin.getPassword().length() < 12) {
            throw new SQLException("Valid admin details and a password of at least 12 characters are required.");
        }
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                admin.setPassword(PasswordUtil.hashPassword(admin.getPassword()));
                s.persist(admin);
                tx.commit();
                return admin.getId();
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw new SQLException("Could not create admin.", e);
            }
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException(e); }
    }

    public Admin authenticate(String email, String password) throws SQLException {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Admin admin = s.createQuery(
                "FROM Admin a WHERE a.email = :email", Admin.class)
                .setParameter("email", email).uniqueResult();
            if (admin != null &&
                PasswordUtil.verifyPassword(password, admin.getPassword())) {
                admin.setPassword(null);
                return admin;
            }
            return null;
        } catch (Exception e) { throw new SQLException("Admin authentication failed.", e); }
    }
}
