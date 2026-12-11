package com.college.relationship;

import jakarta.persistence.*;

@Entity
@Table(name = "relationship_courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    public Course() {}

    public Course(String title) {
        this.title = title;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
}
