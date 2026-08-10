package com.technova.ems.concurrency;

/**
 * Multithreading Assignment - Task 6.
 * A separate demo ID generator (kept apart from util.IdGenerator, which
 * drives real employee registration) used only to demonstrate a
 * class-level (static synchronized) lock. The lock here is held on
 * EmployeeIdGenerator.class, not on any single instance.
 */
public class EmployeeIdGenerator {

    private static int nextId = 1;

    private EmployeeIdGenerator() {
    }

    public static synchronized String generateId() {
        return "EMP" + nextId++;
    }

    /** Resets the counter so the demo can be re-run cleanly from the menu. */
    static synchronized void resetForDemo() {
        nextId = 1;
    }
}
