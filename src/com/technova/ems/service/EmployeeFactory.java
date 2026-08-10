package com.technova.ems.service;

import com.technova.ems.exception.InvalidInputException;
import com.technova.ems.model.*;

import java.time.LocalDate;

/**
 * Creates the correct Employee subclass based on Employee Type (Section 6.2).
 * Demonstrates method overloading: one overload accepts an explicit
 * Employment Status, the other defaults new hires to ACTIVE.
 */
public class EmployeeFactory {

    private EmployeeFactory() {
    }

    // Overload 1: explicit employment status.
    public static Employee createEmployee(EmployeeCategory category, String empId, String name,
                                           int age, Gender gender, String email, String mobile,
                                           Department department, double salary,
                                           LocalDate joiningDate, EmploymentStatus status)
            throws InvalidInputException {
        switch (category) {
            case DEVELOPER:
                return new Developer(empId, name, age, gender, email, mobile, department, salary,
                        joiningDate, status);
            case TESTER:
                return new Tester(empId, name, age, gender, email, mobile, department, salary,
                        joiningDate, status);
            case HR_EXECUTIVE:
                return new HRExecutive(empId, name, age, gender, email, mobile, department, salary,
                        joiningDate, status);
            case MANAGER:
                return new Manager(empId, name, age, gender, email, mobile, department, salary,
                        joiningDate, status);
            default:
                throw new InvalidInputException("Unsupported employee type: " + category);
        }
    }

    // Overload 2: new registrations default to ACTIVE status (FR-005).
    public static Employee createEmployee(EmployeeCategory category, String empId, String name,
                                           int age, Gender gender, String email, String mobile,
                                           Department department, double salary,
                                           LocalDate joiningDate) throws InvalidInputException {
        return createEmployee(category, empId, name, age, gender, email, mobile, department,
                salary, joiningDate, EmploymentStatus.ACTIVE);
    }
}
