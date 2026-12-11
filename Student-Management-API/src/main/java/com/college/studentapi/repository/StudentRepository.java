package com.college.studentapi.repository;

import com.college.studentapi.entity.Student;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByDepartment_CodeIgnoreCase(String code, Pageable pageable);

    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.department LEFT JOIN FETCH s.courses WHERE s.id = :id")
    Optional<Student> findDetailedById(@Param("id") Long id);
}
