package com.technova.ems.concurrency;

import com.technova.ems.model.Employee;
import com.technova.ems.model.EmploymentStatus;
import com.technova.ems.service.EmployeeService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Multithreading Assignment - Task 9.
 * Submits 3 independent report tasks to a FIXED thread pool of exactly 2
 * threads, so students can see that only 2 tasks run concurrently while
 * the 3rd waits for a worker to free up.
 */
public class ExecutorPoolDemo {

    private final EmployeeService employeeService;

    public ExecutorPoolDemo(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void run() {
        System.out.println("=== Task 9: ExecutorService Thread Pool ===");

        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> {
            System.out.println("[Task 1 - Total Employee Count] running on thread: "
                    + Thread.currentThread().getName());
            sleepQuietly(300);
            System.out.println("[Task 1] Total employee count = " + employeeService.getCount());
        });

        executor.submit(() -> {
            System.out.println("[Task 2 - Active Employee Count] running on thread: "
                    + Thread.currentThread().getName());
            sleepQuietly(300);
            long active = countByStatus(EmploymentStatus.ACTIVE);
            System.out.println("[Task 2] Active employee count = " + active);
        });

        executor.submit(() -> {
            System.out.println("[Task 3 - Average Salary] running on thread: "
                    + Thread.currentThread().getName());
            sleepQuietly(300);
            System.out.println("[Task 3] Average salary = " + averageSalary());
        });

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Expected learning: 3 tasks were submitted, but only 2 worker threads "
                + "in the pool ever run at the same time - the 3rd task had to wait its turn.");
    }

    private long countByStatus(EmploymentStatus status) {
        long count = 0;
        for (Employee e : employeeService.getAll()) {
            if (e.getStatus() == status) count++;
        }
        return count;
    }

    private double averageSalary() {
        Employee[] all = employeeService.getAll();
        if (all.length == 0) return 0.0;
        double total = 0;
        for (Employee e : all) total += e.getSalary();
        return total / all.length;
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
