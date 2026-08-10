package com.technova.ems.service;

import com.technova.ems.model.User;

/**
 * Handles authentication (Section 5 of BRS: FR-001 to FR-004).
 *
 * Predefined users are stored in a fixed-size array (Allowed Technology:
 * Arrays for in-memory data storage). The maximum permitted failed login
 * attempts is a configurable constant (FR-003 business rule).
 */
public class AuthService {

    // Configurable in one place, as required by FR-003.
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final User[] users;
    private int failedAttempts;
    private boolean authenticated;
    private User currentUser;

    public AuthService() {
        // At least one valid user is always available (FR-002 business rule).
        this.users = new User[]{
                new User("admin", "admin123"),
                new User("hrmanager", "hr@123")
        };
        this.failedAttempts = 0;
        this.authenticated = false;
    }

    /**
     * Attempts to log in with the given credentials.
     *
     * @return true if authentication succeeded.
     */
    public boolean login(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("Username and Password are mandatory.");
            return false;
        }

        for (User user : users) {
            if (user.matches(username, password)) {
                authenticated = true;
                currentUser = user;
                failedAttempts = 0; // successful login resets the count (FR-003)
                return true;
            }
        }

        failedAttempts++;
        return false;
    }

    public boolean hasExceededMaxAttempts() {
        return failedAttempts >= MAX_LOGIN_ATTEMPTS;
    }

    public int remainingAttempts() {
        return Math.max(0, MAX_LOGIN_ATTEMPTS - failedAttempts);
    }

    public void logout() {
        this.authenticated = false;
        this.currentUser = null;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public String getCurrentUsername() {
        return currentUser != null ? currentUser.getUsername() : null;
    }
}
