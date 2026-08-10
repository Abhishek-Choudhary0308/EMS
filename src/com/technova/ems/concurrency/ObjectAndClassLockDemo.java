package com.technova.ems.concurrency;

import com.technova.ems.model.Employee;

import java.util.HashSet;
import java.util.Set;

/**
 * Multithreading Assignment - Task 5 (synchronized block + object lock)
 * and Task 6 (class-level lock), combined under menu option 5
 * "Object Lock and Class Lock" exactly as the required menu lists it.
 */
public class ObjectAndClassLockDemo {

    private static final double INITIAL_SALARY = 50000;
    private static final int UPDATES_PER_THREAD = 1000;
    private static final int NUMBER_OF_THREADS = 2;
    private static final double INCREMENT_AMOUNT = 1;

    public void run() {
        System.out.println("=== Task 5: synchronized Block + Object Lock ===");
        runSynchronizedBlockSalaryUpdate();
        runObjectLockDemonstration();

        System.out.println();
        System.out.println("=== Task 6: Class-Level Lock ===");
        runClassLevelLockDemo();
    }

    // ---- Task 5, part 1: same salary race-fix, but using a synchronized block ----
    private void runSynchronizedBlockSalaryUpdate() {
        System.out.println("\n[Part A] Salary update using synchronized(this) block:");

        Employee emp = RaceConditionDemo.newDemoEmployee(INITIAL_SALARY);

        Runnable incrementJob = () -> {
            for (int i = 0; i < UPDATES_PER_THREAD; i++) {
                emp.incrementSalarySafeBlock(INCREMENT_AMOUNT); // synchronized(this) block
            }
        };

        Thread t1 = new Thread(incrementJob, "Block-Thread-1");
        Thread t2 = new Thread(incrementJob, "Block-Thread-2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        double expected = INITIAL_SALARY + (NUMBER_OF_THREADS * UPDATES_PER_THREAD * INCREMENT_AMOUNT);
        System.out.println("Expected salary = " + expected);
        System.out.println("Actual salary   = " + emp.getSalary());
    }

    // ---- Task 5, part 2: emp1 and emp2 have DIFFERENT object locks ----
    private void runObjectLockDemonstration() {
        System.out.println("\n[Part B] Two employees, two different object locks:");

        Employee emp1 = RaceConditionDemo.newDemoEmployee(30000);
        Employee emp2 = RaceConditionDemo.newDemoEmployee(35000);

        Thread thread1 = new Thread(() -> {
            synchronized (emp1) {
                System.out.println(Thread.currentThread().getName() + " entering lock on emp1");
                sleepQuietly(200);
                System.out.println(Thread.currentThread().getName() + " leaving lock on emp1");
            }
        }, "Lock-Thread-emp1");

        Thread thread2 = new Thread(() -> {
            synchronized (emp2) {
                System.out.println(Thread.currentThread().getName() + " entering lock on emp2");
                sleepQuietly(200);
                System.out.println(Thread.currentThread().getName() + " leaving lock on emp2");
            }
        }, "Lock-Thread-emp2");

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Notice both threads ran concurrently (their message lines interleave) "
                + "because emp1 and emp2 are DIFFERENT objects with DIFFERENT locks - "
                + "locking one never blocks the other.");
    }

    // ---- Task 6: static synchronized generateId() uses a class-level lock ----
    private void runClassLevelLockDemo() {
        EmployeeIdGenerator.resetForDemo();
        String[] generatedIds = new String[10];
        Object storeLock = new Object();
        int[] nextSlot = {0};

        Runnable idJob = () -> {
            for (int i = 0; i < 5; i++) {
                String id = EmployeeIdGenerator.generateId(); // class-level (static) lock
                synchronized (storeLock) {
                    generatedIds[nextSlot[0]++] = id;
                }
            }
        };

        Thread t1 = new Thread(idJob, "IdGen-Thread-1");
        Thread t2 = new Thread(idJob, "IdGen-Thread-2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Generated IDs (10 total, 5 per thread):");
        Set<String> uniqueIds = new HashSet<>();
        for (String id : generatedIds) {
            System.out.println("  " + id);
            uniqueIds.add(id);
        }
        System.out.println("Duplicate IDs found: " + (uniqueIds.size() != generatedIds.length));
        System.out.println("Explanation: generateId() is 'static synchronized', so the lock is held "
                + "on EmployeeIdGenerator.class itself (a class-level lock), not on any instance - "
                + "that is why both threads can never generate an ID at the same time.");
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
