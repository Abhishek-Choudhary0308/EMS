package com.technova.ems.concurrency;

import com.technova.ems.model.Employee;

/**
 * Multithreading Assignment - Task 4.
 * Identical scenario to Task 3, but each increment now goes through
 * Employee.incrementSalarySafe(), which is a synchronized method
 * (object-level lock). The lost-update problem is fixed.
 */
public class SynchronizedFixDemo {

    private static final double INITIAL_SALARY = 50000;
    private static final int UPDATES_PER_THREAD = 1000;
    private static final int NUMBER_OF_THREADS = 2;
    private static final double INCREMENT_AMOUNT = 1;

    public void run() {
        System.out.println("=== Task 4: Fix Race Condition - synchronized method ===");

        Employee emp = RaceConditionDemo.newDemoEmployee(INITIAL_SALARY);

        Runnable incrementJob = () -> {
            for (int i = 0; i < UPDATES_PER_THREAD; i++) {
                emp.incrementSalarySafe(INCREMENT_AMOUNT); // synchronized method
            }
        };

        Thread t1 = new Thread(incrementJob, "Sync-Thread-1");
        Thread t2 = new Thread(incrementJob, "Sync-Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted while waiting for synchronized-fix threads.");
        }

        double expected = INITIAL_SALARY + (NUMBER_OF_THREADS * UPDATES_PER_THREAD * INCREMENT_AMOUNT);

        System.out.println("Initial salary = " + INITIAL_SALARY);
        System.out.println("Expected salary = " + expected);
        System.out.println("Actual salary   = " + emp.getSalary());
        System.out.println(emp.getSalary() == expected
                ? "Result: CORRECT - synchronized method prevented the race condition."
                : "Result: UNEXPECTED - value did not match (should not happen with synchronized).");
    }
}
