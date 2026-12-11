package com.college.studentapi.controller;

import com.college.studentapi.entity.Department;
import com.college.studentapi.entity.Course;
import com.college.studentapi.repository.DepartmentRepository;
import com.college.studentapi.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LookupController {
    private final DepartmentRepository departments;
    private final CourseRepository courses;

    public LookupController(DepartmentRepository departments,
                             CourseRepository courses) {
        this.departments = departments;
        this.courses = courses;
    }

    @GetMapping("/departments")
    public List<Department> departments() {
        return departments.findAll();
    }

    @GetMapping("/courses")
    public List<Course> courses() {
        return courses.findAll();
    }
}
