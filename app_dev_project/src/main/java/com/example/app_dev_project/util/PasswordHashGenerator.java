package com.example.app_dev_project.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utility class for generating BCrypt password hashes
 * Used for creating password hashes for database seeding
 */
public class PasswordHashGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("admin123: " + encoder.encode("admin123"));
        System.out.println("staff123: " + encoder.encode("staff123"));
        System.out.println("student123: " + encoder.encode("student123"));
    }
}

