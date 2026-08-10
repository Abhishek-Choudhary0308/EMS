package com.technova.ems.util;

/**
 * Generates unique, sequential Employee IDs (FR-005: Employee ID is
 * mandatory, unique, and system-generated).
 *
 * Demonstrates a static variable, a static initialization block, and
 * a static method shared across the whole application.
 */
public class IdGenerator {

    private static int counter;

    static {
        // Application starts with no employee records (Section 12.1),
        // so the first generated ID is EMP001.
        counter = 0;
    }

    private IdGenerator() {
        // Utility class - prevent instantiation.
    }

    public static synchronized String nextEmployeeId() {
        counter++;
        return String.format("EMP%03d", counter);
    }
}
