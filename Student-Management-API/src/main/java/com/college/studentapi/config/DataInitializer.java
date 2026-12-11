package com.college.studentapi.config;

import com.college.studentapi.entity.*;
import com.college.studentapi.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedData(DepartmentRepository departments,
                               CourseRepository courses,
                               StudentRepository students) {
        return args -> {
            if (departments.count() == 0) {
                Department cse = new Department();
                cse.setCode("CSE");
                cse.setName("Computer Science");
                departments.save(cse);

                Department it = new Department();
                it.setCode("IT");
                it.setName("Information Technology");
                departments.save(it);

                Department ece = new Department();
                ece.setCode("ECE");
                ece.setName("Electronics");
                departments.save(ece);
            }

            if (courses.count() == 0) {
                for (String[] item : new String[][] {
                    {"JAVA", "Java Programming"},
                    {"DBMS", "Database Management"},
                    {"WEB", "Web Development"},
                    {"CN", "Computer Networks"}
                }) {
                    Course course = new Course();
                    course.setCode(item[0]);
                    course.setTitle(item[1]);
                    courses.save(course);
                }
            }

            if (students.count() == 0) {
                Department cse = departments.findByCodeIgnoreCase("CSE")
                    .orElseThrow();
                Course java = courses.findAll().stream()
                    .filter(c -> c.getCode().equals("JAVA"))
                    .findFirst().orElseThrow();

                Student student = new Student();
                student.setName("Aarav Sharma");
                student.setEmail("aarav@example.com");
                student.setAge(20);
                student.setDepartment(cse);
                student.getCourses().add(java);
                students.save(student);
            }
        };
    }
}
