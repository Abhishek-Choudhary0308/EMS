package com.technova.ems.concurrency;

import com.technova.ems.exception.InvalidInputException;
import com.technova.ems.model.Department;
import com.technova.ems.model.EmployeeCategory;
import com.technova.ems.model.Gender;
import com.technova.ems.model.EmploymentStatus;
import com.technova.ems.model.Employee;
import com.technova.ems.service.EmployeeFactory;

import java.time.LocalDate;

/**
 * Multithreading Assignment - Task 3.
 * Two threads increment the SAME Employee's salary 1000 times each,
 * WITHOUT any synchronization, to demonstrate a lost-update race condition.
 * This demo employee is intentionally kept separate from the shared
 * EmployeeService store so the corrupted result never leaks into reports.
 */
public class RaceConditionDemo {

    private static final double INITIAL_SALARY = 50000;
    private static final int UPDATES_PER_THREAD = 1000;
    private static final int NUMBER_OF_THREADS = 2;
    private static final double INCREMENT_AMOUNT = 1;

    public void run() {
        System.out.println("=== Task 3: Race Condition (Unsynchronized) ===");

        Employee emp = newDemoEmployee(INITIAL_SALARY);

        Runnable incrementJob = () -> {
            for (int i = 0; i < UPDATES_PER_THREAD; i++) {
                emp.incrementSalaryUnsafe(INCREMENT_AMOUNT); // NOT synchronized on purpose
            }
        };

        Thread t1 = new Thread(incrementJob, "Race-Thread-1");
        Thread t2 = new Thread(incrementJob, "Race-Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted while waiting for race-condition threads.");
        }

        double expected = INITIAL_SALARY + (NUMBER_OF_THREADS * UPDATES_PER_THREAD * INCREMENT_AMOUNT);

        System.out.println("Initial salary = " + INITIAL_SALARY);
        System.out.println("Expected salary = " + expected);
        System.out.println("Actual salary   = " + emp.getSalary());

        if (emp.getSalary() != expected) {
            System.out.println("Result: Race condition observed - some increments were LOST "
                    + "because two threads updated salary without synchronization.");
        } else {
            System.out.println("Result: No lost update was observed on this run "
                    + "(race conditions are timing-dependent and not guaranteed every run, "
                    + "but the code is still unsafe).");
        }
    }

    static Employee newDemoEmployee(double salary) {
        try {
            return EmployeeFactory.createEmployee(
                    EmployeeCategory.DEVELOPER, "DEMO-EMP", "Concurrency Demo Employee", 30,
                    Gender.OTHER, "demo.employee@technova.com", "9000000000",
                    Department.SOFTWARE_DEVELOPMENT, salary, LocalDate.now(),
                    EmploymentStatus.ACTIVE);
        } catch (InvalidInputException e) {
            // Cannot happen with the fixed, valid demo values above.
            throw new IllegalStateException("Unexpected error creating demo employee.", e);
        }
    }
}
