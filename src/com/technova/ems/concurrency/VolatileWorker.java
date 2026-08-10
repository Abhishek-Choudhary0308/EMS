package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 12.
 * A worker whose loop condition is a `volatile` flag, so a change made by
 * the main thread (stop()) is immediately VISIBLE to this worker thread.
 */
public class VolatileWorker implements Runnable {

    private volatile boolean running = true;

    @Override
    public void run() {
        int tick = 0;
        while (running) {
            tick++;
            if (tick % 5 == 0) { // avoid flooding the console
                System.out.println("Worker tick #" + tick + " on thread "
                        + Thread.currentThread().getName());
            }
            sleepQuietly(50);
        }
        System.out.println("Worker stopped");
    }

    public void stop() {
        running = false;
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
