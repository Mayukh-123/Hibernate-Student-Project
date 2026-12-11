package com.college.repository;

import com.college.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByEmail(String email);

    List<Student> findByNameContaining(String name);

    @Query("SELECT s FROM Student s WHERE s.email = ?1")
    List<Student> findStudentByEmail(String email);
}