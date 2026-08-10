package com.technova.ems.model;

import java.time.LocalDate;

public class Developer extends Employee {

    public Developer(String empId, String name, int age, Gender gender, String email,
                      String mobile, Department department, double salary,
                      LocalDate joiningDate, EmploymentStatus status) {
        super(empId, name, age, gender, email, mobile, department,
                EmployeeCategory.DEVELOPER, salary, joiningDate, status);
    }

    @Override
    public String dailyWork() {
        return "Develop new features, fix reported defects, and participate in code reviews.";
    }
}
