package com.college;

import com.college.mapping.Address;
import com.college.mapping.Status;
import com.college.mapping.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MappingDemo {

    public static void main(String[] args) {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD is missing.");
        }

        try (SessionFactory factory = new Configuration()
                .configure("hibernate-problem3.cfg.xml")
                .setProperty("hibernate.connection.password", password)
                .buildSessionFactory();
             Session session = factory.openSession()) {

            session.beginTransaction();

            Student student = new Student(
                "Mapping Demo",
                Status.ACTIVE,
                new Address("Mumbai", "Maharashtra", "400001"),
                20
            );

            session.persist(student);
            session.getTransaction().commit();

            System.out.println("Student saved successfully!");
            System.out.println("Generated ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Status: " + student.getStatus());
            System.out.println("City: " + student.getAddress().getCity());
            System.out.println("Age (Transient): " + student.getAge());
        }
    }
}
