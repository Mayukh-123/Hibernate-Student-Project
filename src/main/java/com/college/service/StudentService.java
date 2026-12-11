package com.college.service;

import com.college.model.Student;
import com.college.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepo;

    public StudentService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public Student registerStudent(Student s) {
        return studentRepo.save(s);
    }
}