package com.college;

import com.college.relationship.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class RelationshipDemo {

    public static void main(String[] args) {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD is missing.");
        }

        try (SessionFactory factory = new Configuration()
                .configure("hibernate-problem4.cfg.xml")
                .setProperty("hibernate.connection.password", password)
                .buildSessionFactory();
             Session session = factory.openSession()) {

            session.beginTransaction();

            Course course = new Course("Hibernate");

            // Save course first because ManyToMany has no cascade.
            session.persist(course);

            Department department = new Department("Computer Science");

            Student student = new Student("Mayukh");
            student.addCourse(course);

            // Department cascade saves its student.
            department.addStudent(student);
            session.persist(department);

            session.getTransaction().commit();

            System.out.println("Department saved: " + department.getName());
            System.out.println("Student saved: " + student.getName());
            System.out.println("Student ID: " + student.getId());
            System.out.println("Course enrolled: " + course.getTitle());
            System.out.println("Students in department: "
                    + department.getStudents().size());
            System.out.println("Courses enrolled: "
                    + student.getCourses().size());
        }
    }
}
