
package com.smartretail.model;

public abstract class User {

    // Private attributes: Encapsulation
    private int userId;
    private String fullName;
    private String email;

    // Constructor
    public User(int userId, String fullName, String email) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Abstract method: implemented by child classes
    public abstract String getRole();

    // Common method shared by all users
    public void displayProfile() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Role: " + getRole());
    }
}
