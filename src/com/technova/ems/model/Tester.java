package com.technova.ems.model;

import java.time.LocalDate;

public class Tester extends Employee {

    public Tester(String empId, String name, int age, Gender gender, String email,
                   String mobile, Department department, double salary,
                   LocalDate joiningDate, EmploymentStatus status) {
        super(empId, name, age, gender, email, mobile, department,
                EmployeeCategory.TESTER, salary, joiningDate, status);
    }

    @Override
    public String dailyWork() {
        return "Prepare test cases, execute test cycles, and report defects.";
    }
}
