package com.college;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import com.college.model.Student;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JpaDemo {

    public static void main(String[] args) {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                "DB_PASSWORD environment variable is not set."
            );
        }

        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.password", password);

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("studentPU", properties);

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            System.out.println("--- JPA STUDENT RECORDS ---");

            List<Student> students = em.createQuery(
                "SELECT s FROM Student s ORDER BY s.id",
                Student.class
            ).setMaxResults(5).getResultList();

            for (Student student : students) {
                System.out.println(
                    student.getId() + " | " +
                    student.getName() + " | " +
                    student.getEmail()
                );
            }

            System.out.println("Records displayed: " + students.size());

            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
            emf.close();
        }
    }
}