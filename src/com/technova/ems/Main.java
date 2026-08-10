package com.technova.ems;

import com.technova.ems.service.AuthService;
import com.technova.ems.service.EmployeeService;
import com.technova.ems.service.ReportService;
import com.technova.ems.ui.DashboardMenu;
import com.technova.ems.ui.LoginMenu;

/**
 * Employee Management System (EMS) - Phase 1 (Core Java, console-based).
 * Implements the Business Process Flow from Appendix A of the BRS:
 * Application launch -> Login -> Dashboard -> (Employee Mgmt | Reports)
 * -> back to Dashboard -> Logout -> Exit.
 */
public class Main {

    public static void main(String[] args) {
        AuthService authService = new AuthService();
        EmployeeService employeeService = new EmployeeService();
        ReportService reportService = new ReportService(employeeService);

        LoginMenu loginMenu = new LoginMenu();
        DashboardMenu dashboardMenu = new DashboardMenu(authService, employeeService, reportService);

        loginMenu.showWelcome();

        boolean exitApplication = false;
        while (!exitApplication) {
            boolean loggedIn = loginMenu.login(authService);
            if (!loggedIn) {
                // Max login attempts exceeded - close safely (FR-003).
                break;
            }
            exitApplication = dashboardMenu.show();
            // If the user logged out instead of exiting, the outer loop
            // returns to the Login screen (FR-004 / Appendix B).
        }
    }
}
