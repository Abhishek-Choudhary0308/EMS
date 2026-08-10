package com.technova.ems.model;

import java.time.LocalDate;

public class Manager extends Employee {

    public Manager(String empId, String name, int age, Gender gender, String email,
                    String mobile, Department department, double salary,
                    LocalDate joiningDate, EmploymentStatus status) {
        super(empId, name, age, gender, email, mobile, department,
                EmployeeCategory.MANAGER, salary, joiningDate, status);
    }

    @Override
    public String dailyWork() {
        return "Allocate tasks, monitor project progress, and review team performance.";
    }
}
