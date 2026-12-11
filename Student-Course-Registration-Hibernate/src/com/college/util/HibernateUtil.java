package com.college.util;

import java.util.HashMap;
import java.util.Map;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public final class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private HibernateUtil() {}

    private static SessionFactory buildSessionFactory() {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new ExceptionInInitializerError("DB_PASSWORD is not configured.");
        }

        Map<String, Object> settings = new HashMap<>();
        settings.put("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        settings.put("hibernate.connection.url",
            "jdbc:mysql://localhost:3306/course_registration_db?useSSL=false&serverTimezone=UTC");
        settings.put("hibernate.connection.username",
            System.getenv().getOrDefault("DB_USER", "root"));
        settings.put("hibernate.connection.password", password);
        settings.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        settings.put("hibernate.hbm2ddl.auto", "validate");
        settings.put("hibernate.show_sql", "false");

        StandardServiceRegistry registry =
            new StandardServiceRegistryBuilder().applySettings(settings).build();

        try {
            return new MetadataSources(registry)
                .addAnnotatedClass(com.college.model.Student.class)
                .addAnnotatedClass(com.college.model.Course.class)
                .addAnnotatedClass(com.college.model.Registration.class)
                .addAnnotatedClass(com.college.model.Admin.class)
                .buildMetadata().buildSessionFactory();
        } catch (Throwable e) {
            StandardServiceRegistryBuilder.destroy(registry);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null) SESSION_FACTORY.close();
    }
}
