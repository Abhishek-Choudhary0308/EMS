package com.technova.ems.service;

import com.technova.ems.model.Department;
import com.technova.ems.model.Employee;
import com.technova.ems.model.EmployeeCategory;
import com.technova.ems.model.EmploymentStatus;

/**
 * Generates summarized reports from the latest employee data (FR-011).
 * Operates purely on data handed to it - keeps EmployeeService as the
 * single source of truth for storage.
 */
public class ReportService {

    private final EmployeeService employeeService;

    public ReportService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void printStatusSummary() {
        Employee[] all = employeeService.getAll();
        if (all.length == 0) {
            System.out.println("No employee data is available for reporting.");
            return;
        }

        int active = 0, inactive = 0, suspended = 0;
        for (Employee e : all) {
            if (e.getStatus() == EmploymentStatus.ACTIVE) active++;
            else if (e.getStatus() == EmploymentStatus.INACTIVE) inactive++;
            else if (e.getStatus() == EmploymentStatus.SUSPENDED) suspended++;
        }

        System.out.println("----- Employee Status Summary -----");
        System.out.println("Total Employees     : " + all.length);
        System.out.println("Active Employees     : " + active);
        System.out.println("Inactive Employees    : " + inactive);
        System.out.println("Suspended Employees   : " + suspended);
    }

    public void printDepartmentWiseCounts() {
        Employee[] all = employeeService.getAll();
        if (all.length == 0) {
            System.out.println("No employee data is available for reporting.");
            return;
        }

        System.out.println("----- Department-wise Employee Count -----");
        for (Department dept : Department.values()) {
            int deptCount = 0;
            for (Employee e : all) {
                if (e.getDepartment() == dept) deptCount++;
            }
            System.out.printf("%-30s : %d%n", dept.getDeptName(), deptCount);
        }
    }

    public void printEmployeeTypeWiseCounts() {
        Employee[] all = employeeService.getAll();
        if (all.length == 0) {
            System.out.println("No employee data is available for reporting.");
            return;
        }

        System.out.println("----- Employee Type-wise Count -----");
        for (EmployeeCategory category : EmployeeCategory.values()) {
            int typeCount = 0;
            for (Employee e : all) {
                if (e.getCategory() == category) typeCount++;
            }
            System.out.printf("%-15s : %d%n", category.getTypeName(), typeCount);
        }
    }

    public void printSalaryReport() {
        Employee[] all = employeeService.getAll();
        if (all.length == 0) {
            System.out.println("No employee data is available for reporting.");
            return;
        }

        double highest = all[0].getSalary();
        double lowest = all[0].getSalary();
        double total = 0;

        for (Employee e : all) {
            double salary = e.getSalary();
            if (salary > highest) highest = salary;
            if (salary < lowest) lowest = salary;
            total += salary;
        }

        double average = total / all.length;

        System.out.println("----- Salary Report -----");
        System.out.printf("Highest Salary  : %.2f%n", highest);
        System.out.printf("Lowest Salary   : %.2f%n", lowest);
        System.out.printf("Average Salary  : %.2f%n", average);
    }
}
