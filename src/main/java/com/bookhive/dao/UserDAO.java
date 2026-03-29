package com.bookhive.dao;

import com.bookhive.model.User;
import java.util.List;

/**
 * UserDAO - Interface defining data access operations for User entity.
 */
public interface UserDAO {

    /** Create a new user (registration). */
    boolean addUser(User user);

    /** Retrieve a user by ID. */
    User getUserById(int userId);

    /** Retrieve a user by username (for login). */
    User getUserByUsername(String username);

    /** Retrieve all users. */
    List<User> getAllUsers();

    /** Update user details. */
    boolean updateUser(User user);

    /** Delete a user by ID. */
    boolean deleteUser(int userId);

    /** Check if username already exists. */
    boolean usernameExists(String username);

    /** Check if email already exists. */
    boolean emailExists(String email);
}
