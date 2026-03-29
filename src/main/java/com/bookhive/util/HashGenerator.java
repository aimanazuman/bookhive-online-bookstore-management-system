package com.bookhive.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * HashGenerator - Run this once to generate BCrypt hashes for sample data.
 * 
 * HOW TO USE:
 * 1. Right-click this file in NetBeans → Run File
 * 2. Copy the printed hashes
 * 3. Paste them into bookhive_schema.sql for the INSERT INTO users statements
 * 4. Re-run the SQL script in MySQL Workbench
 */
public class HashGenerator {

    public static void main(String[] args) {
        String[] passwords = {"admin123", "customer123"};

        System.out.println("=== BCrypt Hash Generator ===\n");
        for (String password : passwords) {
            String hash = BCrypt.hashpw(password, BCrypt.gensalt(10));
            System.out.println("Password: " + password);
            System.out.println("Hash:     " + hash);
            System.out.println();
        }

        System.out.println("=== Copy these hashes into bookhive_schema.sql ===");
        System.out.println("Then re-run the SQL script in MySQL Workbench.");
    }
}
