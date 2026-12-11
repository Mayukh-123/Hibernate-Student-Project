package com.college.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/course_registration_db" +
        "?useSSL=false&serverTimezone=UTC";

    private static final String USER =
        System.getenv().getOrDefault("DB_USER", "root");

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new SQLException(
                "DB_PASSWORD environment variable is not configured."
            );
        }

        // Explicitly register the MySQL JDBC driver.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL JDBC driver class could not be loaded.", e
            );
        }

        return DriverManager.getConnection(URL, USER, password);
    }
}