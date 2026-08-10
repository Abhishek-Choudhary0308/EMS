package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 2.
 * Walks through the exact lifecycle checkpoints requested: NEW -> after
 * start() -> TIMED_WAITING (while sleeping) -> isAlive() before/after
 * join() -> TERMINATED. Also includes the separate one-line "call run()
 * directly" demonstration (also referenced as edge case E1).
 */
public class ThreadLifecycleDemo {

    public void run() {
        System.out.println("=== Task 2: Thread Lifecycle and Methods ===");

        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Lifecycle worker was interrupted while sleeping.");
            }
        });

        // Step 1: created but not started.
        System.out.println("Step 1 - Thread created, not started. State = " + worker.getState());

        // Step 2: name it.
        worker.setName("Lifecycle-Report");
        System.out.println("Step 2 - Thread name set to: " + worker.getName());

        // Step 3: start it.
        worker.start();
        System.out.println("Step 3 - After start(). Name = " + worker.getName()
                + ", State = " + worker.getState());

        // Step 4: give it a moment to enter sleep(500ms), then read its state.
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Step 4 - While worker is sleeping, State = " + worker.getState()
                + " (expected TIMED_WAITING)");

        // Step 5: isAlive() while running.
        System.out.println("Step 5 - isAlive() while running: " + worker.isAlive());

        // Step 6: join - main waits for the worker to finish.
        System.out.println("Step 6 - Main thread calling join() and waiting...");
        try {
            worker.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while joining.");
        }

        // Step 7: isAlive() after join.
        System.out.println("Step 7 - isAlive() after join(): " + worker.isAlive() + " (expected false)");

        // Step 8: final state.
        System.out.println("Step 8 - Final State = " + worker.getState() + " (expected TERMINATED)");

        // Separate one-line demonstration: calling run() directly (not start()).
        System.out.println("\n--- Separate demo: calling run() directly (not start()) ---");
        Thread directCallDemo = new Thread(() ->
                System.out.println("run() executed directly on thread: " + Thread.currentThread().getName()
                        + " (expected: main, NOT a new worker thread)"));
        directCallDemo.run(); // deliberately run(), not start()
    }
}
