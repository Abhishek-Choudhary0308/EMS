package com.technova.ems.ui;

import com.technova.ems.service.AuthService;
import com.technova.ems.util.ConsoleReader;

/**
 * Handles the Welcome Screen and Login flow (Section 5: FR-001 to FR-004).
 */
public class LoginMenu {

    private static final String APP_NAME = "Employee Management System (EMS)";
    private static final String VERSION = "1.0";
    private static final String COMPANY = "TechNova Solutions Pvt. Ltd.";

    /** FR-001: Application Startup - shown once, before the login loop. */
    public void showWelcome() {
        System.out.println("==========================================");
        System.out.println("   " + COMPANY);
        System.out.println("   " + APP_NAME + " - v" + VERSION);
        System.out.println("==========================================");
        System.out.println("Welcome! Please log in to continue.");
    }

    /**
     * FR-002/FR-003: Repeatedly prompts for credentials until the user
     * either logs in successfully or exceeds the maximum login attempts.
     *
     * @return true if login succeeded, false if attempts were exhausted.
     */
    public boolean login(AuthService authService) {
        while (!authService.hasExceededMaxAttempts()) {
            System.out.println();
            String username = ConsoleReader.readNonEmptyString("Username: ");
            String password = ConsoleReader.readNonEmptyString("Password: ");

            if (authService.login(username, password)) {
                System.out.println("\nLogin successful. Welcome, " + username + "!");
                return true;
            }

            System.out.println("Invalid username or password. Attempts remaining: "
                    + authService.remainingAttempts());
        }

        System.out.println("\nMaximum login attempts exceeded. Closing application for security.");
        return false;
    }
}
