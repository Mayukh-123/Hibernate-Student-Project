package com.college.util;

import com.college.dao.AdminDAO;
import com.college.model.Admin;

public class AdminSetup {

    public static void main(String[] args) {

        String name = System.getenv("INITIAL_ADMIN_NAME");
        String email = System.getenv("INITIAL_ADMIN_EMAIL");
        String password = System.getenv("INITIAL_ADMIN_PASSWORD");

        if (name == null || email == null || password == null) {
            System.err.println("Administrator setup variables are missing.");
            return;
        }

        if (password.length() < 12) {
            System.err.println("Administrator password must have at least 12 characters.");
            return;
        }

        AdminDAO dao = new AdminDAO();

        try {
            if (dao.hasAnyAdmin()) {
                System.out.println(
                    "An administrator already exists. Setup refused."
                );
                return;
            }

            Admin admin = new Admin(name, email, password);
            int id = dao.createAdmin(admin);

            System.out.println("Administrator created successfully.");
            System.out.println("Administrator ID: " + id);
            System.out.println("Email: " + email);
            System.out.println("Password stored as a secure hash.");

        } catch (Exception e) {
            System.err.println("Administrator setup failed: " + e.getMessage());
        }
    }
}