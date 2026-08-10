package com.technova.ems.model;

/**
 * Represents an authorized HR user (Section 5 of BRS).
 * At least one valid user is available whenever the system starts
 * (FR-002 business rule), so login is always possible.
 */
public class User {

    private final String username;
    private final String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean matches(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
}
