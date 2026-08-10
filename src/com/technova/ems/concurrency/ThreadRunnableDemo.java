package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 1 (T1.1, T1.2, T1.3).
 * Runs one Thread-subclass worker and one Runnable-based worker, both
 * started via start(), using the exact thread names required by the spec.
 */
public class ThreadRunnableDemo {

    public void run() {
        System.out.println("=== Task 1: Thread and Runnable ===");

        // T1.1 - Thread created by extending Thread.
        System.out.println("\n[1] Thread created by extending Thread:");
        Thread threadSubclass = new EmployeeReportThread("Report-Thread");
        threadSubclass.start();
        joinQuietly(threadSubclass);

        // T1.2 - Thread created using Runnable.
        System.out.println("\n[2] Thread created using Runnable:");
        Thread runnableThread = new Thread(new EmployeeReportTask(), "Report-Runnable");
        runnableThread.start();
        joinQuietly(runnableThread);

        System.out.println("\nBoth threads completed. Notice each printed its own thread name "
                + "(Report-Thread / Report-Runnable) instead of 'main'.");
    }

    private void joinQuietly(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting for " + thread.getName());
        }
    }
}
