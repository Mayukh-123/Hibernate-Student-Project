package com.college.hql;

import jakarta.persistence.*;

@Entity
@Table(name = "hql_students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double cgpa;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department dept;

    public Student() {}

    public Student(String name, double cgpa, Department dept) {
        this.name = name;
        this.cgpa = cgpa;
        this.dept = dept;
    }

    public String getName() { return name; }
    public double getCgpa() { return cgpa; }
}
