package com.technova.ems.exception;

/**
 * Base class for all business-specific exceptions in the EMS
 * (Section 10 of BRS - Exception & Error Handling Requirements).
 */
public class EMSException extends Exception {
    public EMSException(String message) {
        super(message);
    }
}
