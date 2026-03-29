package com.bookhive.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * PasswordUtil - Handles password hashing and verification using BCrypt.
 * Provides secure password storage for the login system.
 */
public class PasswordUtil {

    private static final int BCRYPT_ROUNDS = 10;

    /**
     * Hash a plain-text password using BCrypt.
     * @param plainPassword the raw password
     * @return BCrypt hashed password string
     */
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(BCRYPT_ROUNDS));
    }

    /**
     * Verify a plain-text password against a BCrypt hash.
     * @param plainPassword the raw password to check
     * @param hashedPassword the stored BCrypt hash
     * @return true if password matches, false otherwise
     */
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
