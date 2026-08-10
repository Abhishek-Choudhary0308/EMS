package com.technova.ems.util;

import com.technova.ems.exception.InvalidInputException;

/**
 * Central place for business validation rules (Section 9 of BRS).
 * All methods are static utility methods - no state is kept here.
 */
public class InputValidator {

    private static final String EMAIL_REGEX = "^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$";
    private static final String MOBILE_REGEX = "^[6-9]\\d{9}$"; // 10-digit mobile number
    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 65;

    private InputValidator() {
    }

    public static void validateName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Employee name cannot be blank.");
        }
        if (!name.matches("^[a-zA-Z ]{2,40}$")) {
            throw new InvalidInputException("Employee name must contain only letters and spaces.");
        }
    }

    public static void validateAge(int age) throws InvalidInputException {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new InvalidInputException(
                    "Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
        }
    }

    public static void validateEmail(String email) throws InvalidInputException {
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new InvalidInputException("Invalid email address format.");
        }
    }

    public static void validateMobile(String mobile) throws InvalidInputException {
        if (mobile == null || !mobile.matches(MOBILE_REGEX)) {
            throw new InvalidInputException("Invalid mobile number. Expected a 10-digit number.");
        }
    }

    public static void validateSalary(double salary) throws InvalidInputException {
        if (salary <= 0) {
            throw new InvalidInputException("Salary must be a positive numeric value.");
        }
    }
}
