package com.college.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "registrations",
       uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "course_id"}))
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "registration_date", insertable = false, updatable = false)
    private Timestamp registrationDate;

    @Transient private String courseName;
    @Transient private String instructor;
    @Transient private String duration;
    @Transient private String studentName;
    @Transient private String studentEmail;

    public Registration() {}

    public Registration(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public int getStudentId() { return student == null ? 0 : student.getId(); }
    public void setStudentId(int id) {
        Student s = new Student();
        s.setId(id);
        this.student = s;
    }

    public int getCourseId() { return course == null ? 0 : course.getId(); }
    public void setCourseId(int id) {
        Course c = new Course();
        c.setId(id);
        this.course = c;
    }

    public Timestamp getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Timestamp registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getCourseName() {
        return courseName != null ? courseName : course == null ? null : course.getName();
    }
    public void setCourseName(String value) { courseName = value; }

    public String getInstructor() {
        return instructor != null ? instructor : course == null ? null : course.getInstructor();
    }
    public void setInstructor(String value) { instructor = value; }

    public String getDuration() {
        return duration != null ? duration : course == null ? null : course.getDuration();
    }
    public void setDuration(String value) { duration = value; }

    public String getStudentName() {
        return studentName != null ? studentName : student == null ? null : student.getName();
    }
    public void setStudentName(String value) { studentName = value; }

    public String getStudentEmail() {
        return studentEmail != null ? studentEmail : student == null ? null : student.getEmail();
    }
    public void setStudentEmail(String value) { studentEmail = value; }
}
