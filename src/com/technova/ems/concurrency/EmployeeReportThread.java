package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 1 (T1.1).
 * A Thread created by SUBCLASSING java.lang.Thread and overriding run().
 */
public class EmployeeReportThread extends Thread {

    public EmployeeReportThread(String threadName) {
        super(threadName);
    }

    @Override
    public void run() {
        System.out.println("Employee report started");
        System.out.println("Running on thread: " + Thread.currentThread().getName());
        System.out.println("Employee report completed");
    }
}
