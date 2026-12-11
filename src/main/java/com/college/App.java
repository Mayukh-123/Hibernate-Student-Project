package com.college;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Hibernate;
import com.college.model.Student;
import com.college.model.Registration;

public class App {

    public static void main(String[] args) {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD is missing.");
        }

        try (SessionFactory factory =
                new Configuration().configure().setProperty("hibernate.connection.password", password).buildSessionFactory()) {

            try (Session session = factory.openSession()) {

                System.out.println("--- PAGINATION ---");

                List<Student> students = session.createQuery(
                    "FROM Student ORDER BY id", Student.class
                )
                .setFirstResult(0)
                .setMaxResults(3)
                .list();

                for (Student s : students) {
                    System.out.println(s.getName());
                }

                System.out.println("\n--- LAZY LOADING ---");

                Student student = session.get(Student.class, 10);

                System.out.println("Student: " + student.getName());
                System.out.println(
                    "Registrations loaded: " +
                    Hibernate.isInitialized(student.getRegistrations())
                );

                Hibernate.initialize(student.getRegistrations());

                System.out.println(
                    "After initialization: " +
                    Hibernate.isInitialized(student.getRegistrations())
                );

                System.out.println("\n--- EAGER FETCHING WITH HQL ---");

                List<Student> eagerStudents = session.createQuery(
                    "SELECT DISTINCT s FROM Student s " +
                    "LEFT JOIN FETCH s.registrations r " +
                    "LEFT JOIN FETCH r.course",
                    Student.class
                ).list();

                for (Student s : eagerStudents) {
                    System.out.println(
                        s.getName() + " | Registrations: " +
                        s.getRegistrations().size()
                    );
                }
            }
        }
    }
}
