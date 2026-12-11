package com.college.studentapi.service;

import com.college.studentapi.dto.*;
import com.college.studentapi.entity.*;
import com.college.studentapi.repository.*;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository students;
    private final DepartmentRepository departments;
    private final CourseRepository courses;

    public StudentService(StudentRepository students,
                          DepartmentRepository departments,
                          CourseRepository courses) {
        this.students = students;
        this.departments = departments;
        this.courses = courses;
    }

    public Page<StudentResponse> getAll(String dept, int page, int size) {
        Pageable pageable = PageRequest.of(
            Math.max(0, page),
            Math.max(1, Math.min(size, 100)),
            Sort.by("id").descending()
        );

        Page<Student> result = (dept == null || dept.isBlank())
            ? students.findAll(pageable)
            : students.findByDepartment_CodeIgnoreCase(dept, pageable);

        return result.map(this::toResponse);
    }

    public StudentResponse getById(Long id) {
        Student student = students.findDetailedById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"
            ));
        return toResponse(student);
    }

    public StudentResponse create(StudentRequest request) {
        Student student = new Student();
        applyRequest(student, request);
        return toResponse(students.save(student));
    }

    public StudentResponse update(Long id, StudentRequest request) {
        Student student = students.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"
            ));
        applyRequest(student, request);
        return toResponse(students.save(student));
    }

    public void delete(Long id) {
        Student student = students.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"
            ));
        student.getCourses().clear();
        students.delete(student);
    }

    private void applyRequest(Student student, StudentRequest request) {
        if (request.name() == null || request.name().isBlank()
                || request.email() == null || request.email().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Name and email are required"
            );
        }

        Department department = departments.findById(request.departmentId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid department ID"
            ));

        student.setName(request.name().trim());
        student.setEmail(request.email().trim());
        student.setAge(request.age());
        student.setDepartment(department);

        List<Long> ids = request.courseIds() == null
            ? List.of() : request.courseIds();

        List<Course> selectedCourses = courses.findAllById(ids);
        if (selectedCourses.size() != ids.stream().distinct().count()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "One or more course IDs are invalid"
            );
        }
        student.setCourses(selectedCourses);
    }

    private StudentResponse toResponse(Student student) {
        Department department = student.getDepartment();
        return new StudentResponse(
            student.getId(),
            student.getName(),
            student.getEmail(),
            student.getAge(),
            department == null ? null : department.getId(),
            department == null ? null : department.getName()
                + " (" + department.getCode() + ")",
            student.getCourses().stream().map(Course::getTitle).toList()
        );
    }
}
