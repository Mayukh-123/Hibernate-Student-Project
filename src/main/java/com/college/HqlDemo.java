package com.college;

import com.college.hql.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class HqlDemo {
    public static void main(String[] args) {
        String password = System.getenv("DB_PASSWORD");

        try (SessionFactory factory = new Configuration()
                .configure("hibernate-problem5.cfg.xml")
                .setProperty("hibernate.connection.password", password)
                .buildSessionFactory();
             Session session = factory.openSession()) {

            Transaction tx = session.beginTransaction();

            Department cse = new Department("CSE");
            Department ece = new Department("ECE");

            session.persist(cse);
            session.persist(ece);

            session.persist(new Student("Rahul", 9.2, cse));
            session.persist(new Student("Amit", 8.7, cse));
            session.persist(new Student("Priya", 7.8, cse));
            session.persist(new Student("Neha", 9.0, ece));
            session.persist(new Student("Karan", 8.4, ece));

            tx.commit();

            List<Student> top = session.createQuery(
                "FROM Student s WHERE s.dept.name = :d " +
                "AND s.cgpa > :c ORDER BY s.cgpa DESC",
                Student.class)
                .setParameter("d", "CSE")
                .setParameter("c", 8.0)
                .setMaxResults(10)
                .list();

            System.out.println("\n===== TOP CSE STUDENTS =====");
            for (Student s : top) {
                System.out.println(s.getName() + " | CGPA: " + s.getCgpa());
            }

            List<Object[]> rows = session.createQuery(
                "SELECT s.dept.name, AVG(s.cgpa) " +
                "FROM Student s GROUP BY s.dept.name",
                Object[].class)
                .list();

            System.out.println("\n===== DEPARTMENT AVERAGES =====");
            for (Object[] row : rows) {
                System.out.println(row[0] + " | Average CGPA: " + row[1]);
            }
        }
    }
}
