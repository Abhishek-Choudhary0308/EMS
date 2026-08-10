package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 8.
 * Groups exactly 2 report worker threads under one ThreadGroup and
 * inspects the group's name and activeCount().
 */
@SuppressWarnings("deprecation") // ThreadGroup is legacy API but still valid Core Java.
public class ThreadGroupDemo {

    public void run() {
        System.out.println("=== Task 8: ThreadGroup ===");

        ThreadGroup reportWorkers = new ThreadGroup("ReportWorkers");

        Runnable job = () -> {
            System.out.println(Thread.currentThread().getName() + " running in group "
                    + Thread.currentThread().getThreadGroup().getName());
            sleepQuietly(150);
        };

        Thread t1 = new Thread(reportWorkers, job, "GroupWorker-1");
        Thread t2 = new Thread(reportWorkers, job, "GroupWorker-2");

        t1.start();
        t2.start();

        System.out.println("Group name = " + reportWorkers.getName());
        System.out.println("Active thread count in group = " + reportWorkers.activeCount());

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Both threads in ReportWorkers group have completed.");
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
