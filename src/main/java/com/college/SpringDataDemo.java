package com.college;

import com.college.config.SpringDataConfig;
import com.college.repository.StudentRepository;
import com.college.repository.CourseRepository;
import com.college.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SpringDataDemo {

    public static void main(String[] args) throws Exception {

        // Fix database schema BEFORE Hibernate starts.
        String user = System.getenv().getOrDefault("DB_USER", "root");
        String password = System.getenv("DB_PASSWORD");

        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", user, password);
             Statement statement = connection.createStatement()) {

            try (ResultSet columns =
                    statement.executeQuery("SHOW COLUMNS FROM courses LIKE 'available_seats'")) {

                if (!columns.next()) {
                    statement.executeUpdate(
                        "ALTER TABLE courses ADD COLUMN available_seats INT NOT NULL DEFAULT 0"
                    );
                    System.out.println("Added available_seats column.");
                } else {
                    System.out.println("Course column already exists.");
                }
            }
        }

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringDataConfig.class)) {

            StudentRepository studentRepo =
                context.getBean(StudentRepository.class);

            CourseRepository courseRepo =
                context.getBean(CourseRepository.class);

            StudentService studentService =
                context.getBean(StudentService.class);

            System.out.println("--- STUDENT COUNT ---");
            System.out.println(studentRepo.count());

            System.out.println("--- STUDENTS ---");
            studentRepo.findAll().forEach(s ->
                System.out.println(s.getId() + " | " + s.getName()
                    + " | " + s.getEmail())
            );

            System.out.println("--- COURSES WITH AVAILABLE SEATS ---");
            courseRepo.findByAvailableSeatsGreaterThan(0).forEach(c ->
                System.out.println(c.getId() + " | " + c.getTitle()
                    + " | Seats: " + c.getAvailableSeats())
            );

            System.out.println("--- SERVICE LAYER ---");
            System.out.println("StudentService loaded: " + (studentService != null));

            System.out.println("Spring Data JPA demonstration completed.");
        }
    }
}