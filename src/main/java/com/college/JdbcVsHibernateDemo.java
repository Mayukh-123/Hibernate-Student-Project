package com.college;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.college.model.Student;

public class JdbcVsHibernateDemo {

    public static void main(String[] args) {

        int studentId = 10;

        System.out.println("===== JDBC: MANUAL MAPPING =====");

        // JDBC demonstration
        try {
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String user = System.getenv().getOrDefault("DB_USER", "root");
            String password = System.getenv("DB_PASSWORD");

            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement(
                     "SELECT id, student_name FROM students WHERE id = ?")) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Student s = new Student();
                        s.setId(rs.getInt("id"));
                        s.setName(rs.getString("student_name"));

                        System.out.println("ID: " + s.getId());
                        System.out.println("Name: " + s.getName());
                    } else {
                        System.out.println("Student not found.");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n===== HIBERNATE: AUTOMATIC MAPPING =====");

        // Hibernate demonstration
        try (SessionFactory factory =
                 new Configuration().configure().setProperty("hibernate.connection.password", System.getenv("DB_PASSWORD")).buildSessionFactory();
             Session session = factory.openSession()) {

            Student s2 = session.get(Student.class, studentId);

            if (s2 != null) {
                System.out.println("ID: " + s2.getId());
                System.out.println("Name: " + s2.getName());
            } else {
                System.out.println("Student not found.");
            }
        }
    }
}

