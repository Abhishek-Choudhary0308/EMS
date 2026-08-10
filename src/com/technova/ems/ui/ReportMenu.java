package com.technova.ems.ui;

import com.technova.ems.service.ReportService;
import com.technova.ems.util.ConsoleReader;

/**
 * Menu-driven Reports module (Section 7 / FR-011 of BRS).
 * Users may generate multiple reports in one session before
 * returning to the Dashboard.
 */
public class ReportMenu {

    private final ReportService reportService;

    public ReportMenu(ReportService reportService) {
        this.reportService = reportService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("================ REPORTS ================");
            System.out.println("1. Employee Status Summary (Total/Active/Inactive/Suspended)");
            System.out.println("2. Department-wise Employee Count");
            System.out.println("3. Employee Type-wise Count");
            System.out.println("4. Salary Report (Highest/Lowest/Average)");
            System.out.println("5. Back to Dashboard");
            System.out.println("==========================================");

            int choice = ConsoleReader.readIntInRange("Enter your choice (1-5): ", 1, 5);
            System.out.println();

            switch (choice) {
                case 1:
                    reportService.printStatusSummary();
                    break;
                case 2:
                    reportService.printDepartmentWiseCounts();
                    break;
                case 3:
                    reportService.printEmployeeTypeWiseCounts();
                    break;
                case 4:
                    reportService.printSalaryReport();
                    break;
                case 5:
                    back = true;
                    System.out.println("Returning to Dashboard...");
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
    }
}
