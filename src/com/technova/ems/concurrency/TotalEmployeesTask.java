package com.technova.ems.concurrency;

import com.technova.ems.service.EmployeeService;

import java.util.concurrent.Callable;

/** Multithreading Assignment - Task 11. Returns the total employee count. */
public class TotalEmployeesTask implements Callable<Integer> {

    private final EmployeeService employeeService;

    public TotalEmployeesTask(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public Integer call() {
        return employeeService.getCount();
    }
}
