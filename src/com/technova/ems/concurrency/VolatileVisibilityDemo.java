package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 12 (volatile visibility) and
 * Task 13 (visibility vs atomicity), both under menu option 11
 * "volatile - Visibility" exactly as the required menu lists it.
 */
public class VolatileVisibilityDemo {

    public void run() {
        System.out.println("=== Task 12: volatile - Visibility ===");
        runVisibilityDemo();

        System.out.println();
        System.out.println("=== Task 13: Visibility vs Atomicity ===");
        runAtomicityDemo();
    }

    // ---- Task 12 / Task 13 "Visibility" test ----
    private void runVisibilityDemo() {
        VolatileWorker worker = new VolatileWorker();
        Thread workerThread = new Thread(worker, "Volatile-Worker");

        workerThread.start();
        sleepQuietly(1000);

        System.out.println("Main thread calling stop() now...");
        worker.stop(); // change to the volatile flag - visible to the worker immediately

        try {
            workerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Conclusion: the worker observed the updated 'running' value "
                + "and exited promptly - this is what 'volatile' guarantees: VISIBILITY "
                + "of the latest value across threads.");
    }

    // ---- Task 13 "Atomicity" test: volatile int counter++ is NOT atomic ----
    public void runAtomicityDemo() {
        System.out.println("\n[Atomicity test] volatile int counter, 2 threads x 1000 counter++:");

        VolatileCounter counterHolder = new VolatileCounter();
        int updatesPerThread = 1000;

        Runnable incrementJob = () -> {
            for (int i = 0; i < updatesPerThread; i++) {
                counterHolder.increment(); // counter++ on a volatile field - read+write is NOT atomic
            }
        };

        Thread t1 = new Thread(incrementJob, "Atomicity-Thread-1");
        Thread t2 = new Thread(incrementJob, "Atomicity-Thread-2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        int expected = 2 * updatesPerThread;
        System.out.println("Expected final value = " + expected);
        System.out.println("Actual final value   = " + counterHolder.get());
        System.out.println("Conclusion: 'volatile' only guarantees visibility, NOT atomicity. "
                + "counter++ is really read-increment-write, and volatile does not make those "
                + "three steps a single atomic operation - so the final value is not guaranteed "
                + "to be " + expected + " even though every write is instantly visible. "
                + "(AtomicInteger, not used here, is what would fix this.)");
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Small holder so the volatile int counter can be shared and incremented by both threads. */
    private static class VolatileCounter {
        private volatile int counter = 0;

        void increment() {
            counter++; // deliberately non-atomic despite volatile
        }

        int get() {
            return counter;
        }
    }
}
