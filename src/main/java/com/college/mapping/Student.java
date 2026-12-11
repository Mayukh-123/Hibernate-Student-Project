package com.college.mapping;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Embedded
    private Address address;

    @Transient
    private int age;

    public Student() {
    }

    public Student(String name, Status status, Address address, int age) {
        this.name = name;
        this.status = status;
        this.address = address;
        this.age = age;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Status getStatus() { return status; }
    public Address getAddress() { return address; }
    public int getAge() { return age; }
}
