package com.college.studentapi.dto;

import java.util.List;

public record StudentResponse(
    Long id,
    String name,
    String email,
    Integer age,
    Long departmentId,
    String department,
    List<String> courses
) {}
