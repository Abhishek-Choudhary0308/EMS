package com.technova.ems.concurrency;

import com.technova.ems.service.EmployeeService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Multithreading Assignment - Task 11.
 * invokeAll() runs all 3 report Callables and waits for every result.
 * invokeAny() races 2 Callables and returns only the first one to finish.
 */
public class InvokeAllAnyDemo {

    private final EmployeeService employeeService;

    public InvokeAllAnyDemo(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void run() {
        System.out.println("=== Task 11: invokeAll() and invokeAny() ===");
        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            runInvokeAll(executor);
            runInvokeAny(executor);
        } finally {
            executor.shutdown();
        }
    }

    private void runInvokeAll(ExecutorService executor) {
        System.out.println("\n[invokeAll] - collects ALL task results:");

        List<Callable<Integer>> tasks = new ArrayList<>();
        tasks.add(new TotalEmployeesTask(employeeService));
        tasks.add(new ActiveEmployeesTask(employeeService));
        tasks.add(new InactiveEmployeesTask(employeeService));

        try {
            List<Future<Integer>> results = executor.invokeAll(tasks);
            System.out.println("Total employees    = " + results.get(0).get());
            System.out.println("Active employees    = " + results.get(1).get());
            System.out.println("Inactive employees   = " + results.get(2).get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("A task failed: " + e.getCause());
        }
    }

    private void runInvokeAny(ExecutorService executor) {
        System.out.println("\n[invokeAny] - returns the FIRST completed result:");

        List<Callable<String>> racingTasks = new ArrayList<>();
        racingTasks.add(delayedTask("Fast-Task (300ms)", 300));
        racingTasks.add(delayedTask("Slow-Task (600ms)", 600));

        try {
            String firstResult = executor.invokeAny(racingTasks);
            System.out.println("First completed result = " + firstResult);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("All racing tasks failed: " + e.getCause());
        }

        System.out.println("\nExplanation: invokeAll() waited for and collected results from ALL "
                + "3 tasks. invokeAny() returned as soon as ONE of the 2 racing tasks finished "
                + "(the faster one), ignoring the other.");
    }

    private Callable<String> delayedTask(String name, long delayMillis) {
        return () -> {
            Thread.sleep(delayMillis);
            return name;
        };
    }
}
