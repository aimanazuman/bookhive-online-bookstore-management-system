package com.bookhive.servlet;

import com.bookhive.dao.UserDAO;
import com.bookhive.dao.UserDAOImpl;
import com.bookhive.model.User;
import com.bookhive.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * RegisterServlet - Handles new user registration.
 * GET  /register → displays registration form
 * POST /register → processes registration with validation
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");

        // Server-side validation
        StringBuilder errors = new StringBuilder();

        if (username == null || username.trim().length() < 3) {
            errors.append("Username must be at least 3 characters. ");
        }
        if (password == null || password.length() < 6) {
            errors.append("Password must be at least 6 characters. ");
        }
        if (!password.equals(confirmPassword)) {
            errors.append("Passwords do not match. ");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            errors.append("Full name is required. ");
        }
        if (email == null || !email.contains("@")) {
            errors.append("Valid email is required. ");
        }
        if (userDAO.usernameExists(username)) {
            errors.append("Username already taken. ");
        }
        if (userDAO.emailExists(email)) {
            errors.append("Email already registered. ");
        }

        if (errors.length() > 0) {
            request.setAttribute("error", errors.toString());
            request.setAttribute("username", username);
            request.setAttribute("fullName", fullName);
            request.setAttribute("email", email);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        // Create user with hashed password
        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(PasswordUtil.hashPassword(password));
        user.setFullName(fullName.trim());
        user.setEmail(email.trim());
        user.setRole("CUSTOMER");

        if (userDAO.addUser(user)) {
            request.setAttribute("success", "Registration successful! Please login.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Registration failed. Please try again.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}
