package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 7.
 * Shows an intentional deadlock (inconsistent lock ordering) and then a
 * prevention version (consistent lock ordering). The deadlock threads are
 * daemon threads and main only waits on them with a timeout, so the EMS
 * console application itself never gets permanently stuck.
 */
public class DeadlockDemo {

    public void run() {
        System.out.println("=== Task 7: Deadlock and Prevention ===");
        runIntentionalDeadlockDemo();
        runPreventionDemo();
    }

    private void runIntentionalDeadlockDemo() {
        System.out.println("\n[Intentional Deadlock Demo]");
        System.out.println("Thread 1 locks employeeLock then reportLock.");
        System.out.println("Thread 2 locks reportLock then employeeLock.");
        System.out.println("(This is deliberately unsafe lock ordering - expect the two threads "
                + "to NOT finish within the demo's wait window.)");

        Object employeeLock = new Object();
        Object reportLock = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (employeeLock) {
                System.out.println(Thread.currentThread().getName() + " locked employeeLock, "
                        + "waiting for reportLock...");
                sleepQuietly(200);
                synchronized (reportLock) {
                    System.out.println(Thread.currentThread().getName() + " locked reportLock too.");
                }
            }
        }, "Deadlock-Thread-1");

        Thread t2 = new Thread(() -> {
            synchronized (reportLock) {
                System.out.println(Thread.currentThread().getName() + " locked reportLock, "
                        + "waiting for employeeLock...");
                sleepQuietly(200);
                synchronized (employeeLock) {
                    System.out.println(Thread.currentThread().getName() + " locked employeeLock too.");
                }
            }
        }, "Deadlock-Thread-2");

        // Daemon so a genuine deadlock here can never block the EMS from exiting.
        t1.setDaemon(true);
        t2.setDaemon(true);
        t1.start();
        t2.start();

        // Do not block the console app indefinitely - wait with a timeout only.
        joinWithTimeout(t1, 2000);
        joinWithTimeout(t2, 2000);

        if (t1.isAlive() || t2.isAlive()) {
            System.out.println("Result: DEADLOCK CONFIRMED - both threads are still blocked "
                    + "waiting on each other's lock after the timeout. This is the expected "
                    + "outcome of the intentional deadlock demo.");
        } else {
            System.out.println("Result: Both threads finished (deadlock did not occur this run).");
        }
    }

    public void runPreventionDemo() {
        System.out.println("\n[Deadlock Prevention Demo - consistent lock ordering]");

        Object employeeLock = new Object();
        Object reportLock = new Object();

        Runnable safeJob = () -> {
            // BOTH threads acquire employeeLock first, reportLock second.
            synchronized (employeeLock) {
                System.out.println(Thread.currentThread().getName() + " locked employeeLock.");
                sleepQuietly(100);
                synchronized (reportLock) {
                    System.out.println(Thread.currentThread().getName() + " locked reportLock too.");
                }
            }
        };

        Thread t1 = new Thread(safeJob, "Prevention-Thread-1");
        Thread t2 = new Thread(safeJob, "Prevention-Thread-2");
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Result: Both threads completed successfully - using the SAME lock "
                + "order (employeeLock, then reportLock) in every thread prevents deadlock.");
    }

    private void joinWithTimeout(Thread thread, long millis) {
        try {
            thread.join(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
