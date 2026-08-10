package com.technova.ems.concurrency;

import com.technova.ems.model.Employee;
import com.technova.ems.model.EmploymentStatus;
import com.technova.ems.service.EmployeeService;

import java.util.concurrent.Callable;

/**
 * Multithreading Assignment - Task 11.
 * Returns the count of employees that are NOT active (INACTIVE or SUSPENDED).
 */
public class InactiveEmployeesTask implements Callable<Integer> {

    private final EmployeeService employeeService;

    public InactiveEmployeesTask(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public Integer call() {
        int count = 0;
        for (Employee e : employeeService.getAll()) {
            if (e.getStatus() != EmploymentStatus.ACTIVE) count++;
        }
        return count;
    }
}
