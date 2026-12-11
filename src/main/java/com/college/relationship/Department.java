package com.college.relationship;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "dept", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setDept(this);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public List<Student> getStudents() { return students; }
}
