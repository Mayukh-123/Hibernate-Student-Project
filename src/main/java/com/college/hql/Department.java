package com.college.hql;

import jakarta.persistence.*;

@Entity
@Table(name = "hql_departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
