package com.technova.ems.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Wraps java.util.Scanner and re-prompts the user until valid input is
 * given, so every menu keeps the same "reject blank/invalid, show a
 * message, retry" behaviour (Section 9 of BRS) without duplicating loops.
 */
public class ConsoleReader {

    private static final Scanner SC = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private ConsoleReader() {
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    public static String readNonEmptyString(String prompt) {
        String value;
        while (true) {
            value = readLine(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("  >> This field cannot be blank. Please try again.");
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("  >> Please enter a valid whole number.");
            }
        }
    }

    public static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("  >> Please enter a number between " + min + " and " + max + ".");
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                System.out.println("  >> Please enter a valid numeric value.");
            }
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            String value = readLine(prompt + " (dd-MM-yyyy): ");
            try {
                return LocalDate.parse(value, DATE_FMT);
            } catch (DateTimeParseException e) {
                System.out.println("  >> Please enter a valid date in dd-MM-yyyy format.");
            }
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            String value = readLine(prompt + " (Y/N): ");
            if (value.equalsIgnoreCase("Y")) return true;
            if (value.equalsIgnoreCase("N")) return false;
            System.out.println("  >> Please enter Y or N.");
        }
    }
}
