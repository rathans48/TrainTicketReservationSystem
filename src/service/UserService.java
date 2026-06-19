/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package service;

import dao.UserDAO;
import model.User;
/**
 *
 * @author Rathan S
 */
public class UserService {
    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Handles the business logic for logging in a user.
     * @param email The user's email
     * @param password The user's password
     * @return A User object if successful, null otherwise
     */
    public User login(String email, String password) {
        // 1. Basic Validation
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            System.err.println("Email or password cannot be empty.");
            return null;
        }
        
        // 2. Call the DAO
        User user = userDAO.loginUser(email, password);
        
        // 3. Post-login logic (e.g., logging)
        if (user != null) {
            System.out.println("Login successful for user: " + user.getEmail());
        } else {
            System.err.println("Login failed for email: " + email);
        }
        
        return user;
    }

    /**
     * Handles the business logic for registering a new user.
     * @param email The user's email
     * @param fullName The user's full name
     * @param password The user's password
     * @return The newly created User object, or null on failure
     */
    public User register(String email, String fullName, String password) {
        // 1. Validation logic
        if (email == null || email.trim().isEmpty() || 
            fullName == null || fullName.trim().isEmpty() || 
            password == null || password.isEmpty()) {
            System.err.println("All fields are required for registration.");
            return null;
        }
        
        // (Optional: You could add a userDAO.findUserByEmail(email) 
        //  method to check if the user already exists)

        // 2. Create the user object to be saved
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setFullName(fullName);
        newUser.setPassword(password); // Remember to hash this in a real app!
        
        // 3. Call the DAO to save it
        return userDAO.registerUser(newUser);
    }
    
    /**
     * Gets all users in the system. Admin use only.
     * @return A List of User objects.
     */
    public java.util.List<model.User> getAllUsers() {
        return userDAO.getAllUsers();
    }
    
    /**
     * Resets a user's password to a default value. Admin use.
     * @param userId The ID of the user to reset.
     * @return The new password if successful, null otherwise.
     */
    public String resetUserPassword(long userId) {
        if (userId <= 0) {
            return null;
        }
        
        // This is the new temporary password
        String newDefaultPassword = "password123"; 
        
        // Call the DAO method (which you should already have)
        boolean success = userDAO.resetUserPassword(userId, newDefaultPassword);
        
        if (success) {
            return newDefaultPassword; // Return the new password so the admin can see it
        } else {
            return null; // Failed
        }
    }
    
    /**
     * Updates a user's profile. Admin use.
     */
    public boolean updateUser(long userId, String fullName, String email) {
        if (userId <= 0 || fullName == null || fullName.trim().isEmpty() || 
            email == null || email.trim().isEmpty()) {
            System.err.println("Invalid user data for update.");
            return false;
        }
        // Make sure userDAO.updateUser exists and is correct!
        return userDAO.updateUser(userId, fullName, email); 
    }
}
