package com.technova.ems.exception;

/** Thrown when an operation refers to an Employee ID that does not exist. */
public class EmployeeNotFoundException extends EMSException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
