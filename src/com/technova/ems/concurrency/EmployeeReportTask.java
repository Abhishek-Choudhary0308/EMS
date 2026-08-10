package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 1 (T1.2).
 * The SAME behaviour as EmployeeReportThread, but implemented via the
 * Runnable interface instead of subclassing Thread, so it can be handed
 * to a Thread (or later, an ExecutorService).
 */
public class EmployeeReportTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Employee report started");
        System.out.println("Running on thread: " + Thread.currentThread().getName());
        System.out.println("Employee report completed");
    }
}
