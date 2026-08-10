package com.technova.ems.exception;

/** Thrown when an attempt is made to register a duplicate employee record. */
public class DuplicateEmployeeException extends EMSException {
    public DuplicateEmployeeException(String message) {
        super(message);
    }
}
