package com.technova.ems.service;

import com.technova.ems.exception.DuplicateEmployeeException;
import com.technova.ems.exception.EmployeeNotFoundException;
import com.technova.ems.exception.InvalidInputException;
import com.technova.ems.model.Department;
import com.technova.ems.model.Employee;
import com.technova.ems.model.EmploymentStatus;
import com.technova.ems.model.SearchCriteria;
import com.technova.ems.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Maintains employee records using the Java Collections Framework
 * (java.util.ArrayList) instead of a fixed-size array. Encapsulates
 * every business operation from Section 6 (Employee Management
 * Requirements) behind the same public API as before, so no other
 * class (UI, ReportService, etc.) needed to change.
 */
public class EmployeeService {

    private final List<Employee> employees;

    public EmployeeService() {
        this.employees = new ArrayList<>();
    }

    /** FR-005: Employee Registration. */
    public void register(Employee employee) throws DuplicateEmployeeException {
        for (Employee e : employees) {
            if (e.equals(employee)
                    || e.getEmail().equalsIgnoreCase(employee.getEmail())
                    || e.getMobile().equals(employee.getMobile())) {
                throw new DuplicateEmployeeException(
                        "An employee with the same ID, email, or mobile number already exists.");
            }
        }
        employees.add(employee);
    }

    private int indexOf(String empId) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmpId().equalsIgnoreCase(empId)) {
                return i;
            }
        }
        return -1;
    }

    /** FR-007: View Employee Details (also used internally by update/remove). */
    public Employee getById(String empId) throws EmployeeNotFoundException {
        int idx = indexOf(empId);
        if (idx == -1) {
            throw new EmployeeNotFoundException("No employee found with ID: " + empId);
        }
        return employees.get(idx);
    }

    /**
     * FR-006: Search Employee by a chosen criterion.
     * Returns all matching employees (case-insensitive, partial match on name).
     */
    public Employee[] search(SearchCriteria criteria, String value) throws EmployeeNotFoundException {
        List<Employee> matches = new ArrayList<>();

        for (Employee e : employees) {
            boolean isMatch;
            switch (criteria) {
                case EMPLOYEE_ID:
                    isMatch = e.getEmpId().equalsIgnoreCase(value);
                    break;
                case EMPLOYEE_NAME:
                    isMatch = e.getName().toLowerCase().contains(value.toLowerCase());
                    break;
                case EMAIL_ADDRESS:
                    isMatch = e.getEmail().equalsIgnoreCase(value);
                    break;
                case MOBILE_NUMBER:
                    isMatch = e.getMobile().equals(value);
                    break;
                default:
                    isMatch = false;
            }
            if (isMatch) {
                matches.add(e);
            }
        }

        if (matches.isEmpty()) {
            throw new EmployeeNotFoundException("No employee matches the given " + criteria + ".");
        }

        return matches.toArray(new Employee[0]);
    }

    /**
     * FR-008: Update Employee. Only Email, Mobile, Department, Salary and
     * Employment Status may change; Employee ID and Joining Date never change.
     */
    public void update(String empId, String email, String mobile, Department department,
                        double salary, EmploymentStatus status)
            throws EmployeeNotFoundException, InvalidInputException {
        Employee employee = getById(empId);

        InputValidator.validateEmail(email);
        InputValidator.validateMobile(mobile);
        InputValidator.validateSalary(salary);

        employee.setEmail(email);
        employee.setMobile(mobile);
        employee.setDepartment(department);
        employee.setSalary(salary);
        employee.setStatus(status);
    }

    /** FR-009: Remove Employee (caller obtains confirmation before calling this). */
    public void remove(String empId) throws EmployeeNotFoundException {
        int idx = indexOf(empId);
        if (idx == -1) {
            throw new EmployeeNotFoundException("No employee found with ID: " + empId);
        }
        employees.remove(idx);
    }

    /** Returns a copy of all current employee records. */
    public Employee[] getAll() {
        return employees.toArray(new Employee[0]);
    }

    public int getCount() {
        return employees.size();
    }
}
