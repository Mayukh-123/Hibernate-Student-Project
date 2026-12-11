package com.college.studentapi.dto;

import java.util.List;

public record StudentRequest(
    String name,
    String email,
    Integer age,
    Long departmentId,
    List<Long> courseIds
) {}
