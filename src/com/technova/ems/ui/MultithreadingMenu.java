package com.technova.ems.ui;

import com.technova.ems.concurrency.*;
import com.technova.ems.service.EmployeeService;
import com.technova.ems.util.ConsoleReader;

/**
 * Multithreading Demo submenu (Multithreading Assignment, Section 2).
 * Each option runs one isolated scenario and returns to this menu.
 * Every demo call is wrapped so a failed/unexpected demo result can
 * never terminate the rest of the EMS application (Section 2 requirement).
 */
public class MultithreadingMenu {

    private final EmployeeService employeeService;

    public MultithreadingMenu(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("============ MULTITHREADING DEMO ============");
            System.out.println(" 1. Thread and Runnable");
            System.out.println(" 2. Thread Lifecycle and Methods");
            System.out.println(" 3. Race Condition");
            System.out.println(" 4. Fix Race Condition - synchronized");
            System.out.println(" 5. Object Lock and Class Lock");
            System.out.println(" 6. Deadlock and Prevention");
            System.out.println(" 7. ThreadGroup");
            System.out.println(" 8. ExecutorService Thread Pool");
            System.out.println(" 9. Callable and Future");
            System.out.println("10. invokeAll and invokeAny");
            System.out.println("11. volatile - Visibility");
            System.out.println("12. Edge Cases");
            System.out.println(" 0. Back");
            System.out.println("===============================================");

            int choice = ConsoleReader.readIntInRange("Enter your choice (0-12): ", 0, 12);
            System.out.println();

            switch (choice) {
                case 1:
                    runSafely(() -> new ThreadRunnableDemo().run());
                    break;
                case 2:
                    runSafely(() -> new ThreadLifecycleDemo().run());
                    break;
                case 3:
                    runSafely(() -> new RaceConditionDemo().run());
                    break;
                case 4:
                    runSafely(() -> new SynchronizedFixDemo().run());
                    break;
                case 5:
                    runSafely(() -> new ObjectAndClassLockDemo().run());
                    break;
                case 6:
                    runSafely(() -> new DeadlockDemo().run());
                    break;
                case 7:
                    runSafely(() -> new ThreadGroupDemo().run());
                    break;
                case 8:
                    runSafely(() -> new ExecutorPoolDemo(employeeService).run());
                    break;
                case 9:
                    runSafely(() -> new CallableFutureDemo(employeeService).run());
                    break;
                case 10:
                    runSafely(() -> new InvokeAllAnyDemo(employeeService).run());
                    break;
                case 11:
                    runSafely(() -> new VolatileVisibilityDemo().run());
                    break;
                case 12:
                    runSafely(() -> new EdgeCaseDemo().run());
                    break;
                case 0:
                    back = true;
                    System.out.println("Returning to Dashboard...");
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
    }

    /**
     * Runs a demo and guarantees the EMS keeps running even if a demo
     * throws something unexpected ("A failed demo must not terminate
     * the EMS" - Section 2 of the assignment).
     */
    private void runSafely(Runnable demo) {
        try {
            demo.run();
        } catch (Exception e) {
            System.out.println("\nThis demo encountered an unexpected error and was stopped safely: "
                    + e);
        }
        System.out.println("\n--- Demo finished ---");
    }
}
