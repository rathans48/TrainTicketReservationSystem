/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model;

import java.sql.Timestamp;

/**
 *
 * @author Rathan S
 */
public class User {
    // Fields must match your 'users' table columns
    private long id;
    private String email;
    private String fullName;
    private String password;
    private Timestamp createdAt;

    // A default constructor is good practice
    public User() {
    }
    
    // A constructor for creating a new user (password is needed)
    public User(String email, String fullName, String password) {
        this.email = email;
        this.fullName = fullName;
        this.password = password;
    }

    // A constructor for fetching a user from DB (id and createdAt are included)
    public User(long id, String email, String fullName, Timestamp createdAt) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.createdAt = createdAt;
    }

    // --- Getters and Setters for all fields ---
    // You can auto-generate these in NetBeans (Right-click -> Insert Code -> Getter and Setter)

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
