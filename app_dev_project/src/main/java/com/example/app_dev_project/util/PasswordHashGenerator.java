package com.example.app_dev_project.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utility class to generate BCrypt hashed passwords
 * Run this class to generate hashed passwords for inserting into the database
 */
public class PasswordHashGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Generate hashed passwords
        String adminPassword = encoder.encode("admin123");
        String staffPassword = encoder.encode("staff123");
        String studentPassword = encoder.encode("student123");

        System.out.println("Admin Password (admin123): " + adminPassword);
        System.out.println("Staff Password (staff123): " + staffPassword);
        System.out.println("Student Password (student123): " + studentPassword);
    }
}

