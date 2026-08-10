package com.technova.ems.ui;

import com.technova.ems.service.AuthService;
import com.technova.ems.service.EmployeeService;
import com.technova.ems.service.ReportService;
import com.technova.ems.util.ConsoleReader;

/**
 * Dashboard - the main navigation hub after login (Section 8.4 of BRS).
 * Routes to Employee Management, Reports, the Multithreading Demo
 * (added per the Multithreading Assignment, Section 2), Logout, or Exit.
 */
public class DashboardMenu {

    private final AuthService authService;
    private final EmployeeMenu employeeMenu;
    private final ReportMenu reportMenu;
    private final MultithreadingMenu multithreadingMenu;

    public DashboardMenu(AuthService authService, EmployeeService employeeService,
                          ReportService reportService) {
        this.authService = authService;
        this.employeeMenu = new EmployeeMenu(employeeService);
        this.reportMenu = new ReportMenu(reportService);
        this.multithreadingMenu = new MultithreadingMenu(employeeService);
    }

    /**
     * @return true if the user chose to exit the application entirely,
     *         false if the user logged out (caller should return to Login).
     */
    public boolean show() {
        while (authService.isAuthenticated()) {
            System.out.println();
            System.out.println("================ DASHBOARD ================");
            System.out.println("Logged in as: " + authService.getCurrentUsername());
            System.out.println("1. Employee Management");
            System.out.println("2. Reports");
            System.out.println("3. Multithreading Demo");
            System.out.println("4. Logout");
            System.out.println("5. Exit Application");
            System.out.println("=============================================");

            int choice = ConsoleReader.readIntInRange("Enter your choice (1-5): ", 1, 5);

            switch (choice) {
                case 1:
                    employeeMenu.show();
                    break;
                case 2:
                    reportMenu.show();
                    break;
                case 3:
                    multithreadingMenu.show();
                    break;
                case 4:
                    authService.logout();
                    System.out.println("You have been logged out.");
                    return false;
                case 5:
                    System.out.println("Exiting application. Goodbye!");
                    return true;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
        return false;
    }
}
