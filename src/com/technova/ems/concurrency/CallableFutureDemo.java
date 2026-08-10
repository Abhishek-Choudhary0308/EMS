package com.technova.ems.concurrency;

import com.technova.ems.service.EmployeeService;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Multithreading Assignment - Task 10.
 * Submits a Callable that returns the total employee count via a
 * Future, checks isDone() before and after get(), and separately shows
 * a Callable that throws so future.get() raises ExecutionException.
 */
public class CallableFutureDemo {

    private final EmployeeService employeeService;

    public CallableFutureDemo(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void run() {
        System.out.println("=== Task 10: Callable and Future ===");
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            runSuccessfulCallable(executor);
            runFailingCallable(executor);
        } finally {
            executor.shutdown();
        }
    }

    private void runSuccessfulCallable(ExecutorService executor) {
        System.out.println("\n[Successful Callable]");
        Callable<Integer> task = () -> {
            sleepQuietly(200);
            return employeeService.getCount();
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("future.isDone() before get() = " + future.isDone());
        try {
            Integer count = future.get(); // blocks until the result is available (edge case E7)
            System.out.println("future.isDone() after get()  = " + future.isDone());
            System.out.println("Total employees = " + count);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("Unexpected ExecutionException: " + e.getCause());
        }
    }

    private void runFailingCallable(ExecutorService executor) {
        System.out.println("\n[Callable that throws an exception]");
        Callable<Integer> failingTask = () -> {
            throw new RuntimeException("Simulated failure inside Callable");
        };

        Future<Integer> future = executor.submit(failingTask);
        try {
            future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("Caught expected ExecutionException. Cause: " + e.getCause());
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
