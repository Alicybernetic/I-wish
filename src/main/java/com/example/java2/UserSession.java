package com.example.java2;

/**
 * Singleton class to maintain logged-in user session information
 */
public class UserSession {

    private static UserSession instance;

    private int userId;
    private String username;
    private String email;

    // Private constructor for singleton pattern
    private UserSession() {
    }

    /**
     * Get the singleton instance
     */
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    /**
     * Set user session data after successful login
     */
    public void setUserData(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    /**
     * Clear session data on logout
     */
    public void clearSession() {
        this.userId = 0;
        this.username = null;
        this.email = null;
    }

    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return userId > 0 && username != null;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
