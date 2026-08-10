package com.technova.ems.concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/**
 * Multithreading Assignment - Section 16 (Required Edge Cases E1-E9).
 * Each edge case is isolated in its own try/catch so that one failing
 * or exceptional test never stops the rest of this demo or the EMS.
 */
public class EdgeCaseDemo {

    public void run() {
        System.out.println("=== Task 12 (Menu): Edge Cases ===");
        e1CallRunDirectly();
        e2StartTwice();
        e3InterruptSleepingWorker();
        e4InterruptThreadWaitingInJoin();
        e5SubmitAfterShutdown();
        e6CallableThrowsException();
        e7ReadFutureBeforeCompletion();
        e8DeadlockPreventionVersion();
        e9VolatileCounterNotAtomic();
        System.out.println("\nAll edge cases finished. The EMS application is still running normally.");
    }

    // E1: Call run() directly -> executes on the CURRENT/CALLER thread, not a new thread.
    private void e1CallRunDirectly() {
        System.out.println("\n[E1] Call run() directly (not start())");
        Thread t = new Thread(() ->
                System.out.println("  run() executed on thread: " + Thread.currentThread().getName()
                        + " (expected: main)"));
        t.run();
    }

    // E2: start() twice on the same Thread object -> IllegalThreadStateException.
    private void e2StartTwice() {
        System.out.println("\n[E2] Call start() twice on the same Thread object");
        Thread t = new Thread(() -> sleepQuietly(50));
        t.start();
        sleepQuietly(100); // let it finish first
        try {
            t.start(); // illegal - a Thread cannot be started twice
            System.out.println("  Unexpected: second start() did not throw.");
        } catch (IllegalThreadStateException e) {
            System.out.println("  Caught expected IllegalThreadStateException "
                    + "(a Thread cannot be started more than once).");
        }
    }

    // E3: Interrupt a sleeping worker -> InterruptedException is handled.
    private void e3InterruptSleepingWorker() {
        System.out.println("\n[E3] Interrupt a sleeping worker");
        Thread sleepingWorker = new Thread(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("  Worker woke up normally (unexpected).");
            } catch (InterruptedException e) {
                System.out.println("  Worker caught InterruptedException while sleeping - exiting cleanly.");
            }
        }, "Interruptible-Sleeper");

        sleepingWorker.start();
        sleepQuietly(100);
        sleepingWorker.interrupt();
        try {
            sleepingWorker.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // E4: Interrupt a thread that is waiting in join() -> InterruptedException is handled.
    private void e4InterruptThreadWaitingInJoin() {
        System.out.println("\n[E4] Interrupt a thread waiting in join()");

        Thread longRunningWorker = new Thread(() -> sleepQuietly(5000), "Long-Running-Worker");
        longRunningWorker.setDaemon(true);
        longRunningWorker.start();

        Thread joiningThread = new Thread(() -> {
            try {
                longRunningWorker.join();
                System.out.println("  join() returned normally (unexpected).");
            } catch (InterruptedException e) {
                System.out.println("  Joining thread caught InterruptedException while waiting in join().");
            }
        }, "Joining-Thread");

        joiningThread.start();
        sleepQuietly(200);
        joiningThread.interrupt();
        try {
            joiningThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // E5: Submit a task after executor.shutdown() -> RejectedExecutionException.
    private void e5SubmitAfterShutdown() {
        System.out.println("\n[E5] Submit a task after executor.shutdown()");
        ExecutorService executor = Executors.newFixedThreadPool(1);
        executor.shutdown();
        try {
            executor.submit(() -> System.out.println("  This should never print."));
            System.out.println("  Unexpected: submit() did not throw.");
        } catch (RejectedExecutionException e) {
            System.out.println("  Caught expected RejectedExecutionException.");
        }
    }

    // E6: Callable throws an exception -> Future.get() produces ExecutionException.
    private void e6CallableThrowsException() {
        System.out.println("\n[E6] Callable throws an exception");
        ExecutorService executor = Executors.newFixedThreadPool(1);
        try {
            Callable<Integer> failing = () -> {
                throw new RuntimeException("Simulated Callable failure");
            };
            Future<Integer> future = executor.submit(failing);
            future.get();
            System.out.println("  Unexpected: get() did not throw.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("  Caught expected ExecutionException. Cause: " + e.getCause());
        } finally {
            executor.shutdown();
        }
    }

    // E7: Read a Future before completion -> get() blocks/waits until the result is ready.
    private void e7ReadFutureBeforeCompletion() {
        System.out.println("\n[E7] Read Future before completion");
        ExecutorService executor = Executors.newFixedThreadPool(1);
        try {
            Callable<String> slowTask = () -> {
                Thread.sleep(800);
                return "slow result";
            };
            Future<String> future = executor.submit(slowTask);
            System.out.println("  Immediately after submit, isDone() = " + future.isDone());

            long start = System.currentTimeMillis();
            String result = future.get(); // will WAIT here until the task finishes
            long elapsed = System.currentTimeMillis() - start;

            System.out.println("  get() returned '" + result + "' after waiting ~" + elapsed + " ms "
                    + "(proves get() blocked until the result was ready).");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("  Unexpected ExecutionException: " + e.getCause());
        } finally {
            executor.shutdown();
        }
    }

    // E8: Run the deadlock-prevention version -> both threads must complete.
    private void e8DeadlockPreventionVersion() {
        System.out.println("\n[E8] Run deadlock-prevention version (must complete)");
        new DeadlockDemo().runPreventionDemo();
    }

    // E9: volatile counter++ -> shows volatile is not atomic.
    private void e9VolatileCounterNotAtomic() {
        System.out.println("\n[E9] volatile counter++ is not atomic");
        new VolatileVisibilityDemo().runAtomicityDemo();
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
