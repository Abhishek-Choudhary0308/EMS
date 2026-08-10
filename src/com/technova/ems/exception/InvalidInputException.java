package com.technova.ems.exception;

/** Thrown when user-supplied input fails business validation rules. */
public class InvalidInputException extends EMSException {
    public InvalidInputException(String message) {
        super(message);
    }
}
