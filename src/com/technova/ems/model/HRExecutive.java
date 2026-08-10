package com.technova.ems.model;

import java.time.LocalDate;

public class HRExecutive extends Employee {

    public HRExecutive(String empId, String name, int age, Gender gender, String email,
                        String mobile, Department department, double salary,
                        LocalDate joiningDate, EmploymentStatus status) {
        super(empId, name, age, gender, email, mobile, department,
                EmployeeCategory.HR_EXECUTIVE, salary, joiningDate, status);
    }

    @Override
    public String dailyWork() {
        return "Conduct interviews, manage employee records, and coordinate onboarding.";
    }
}
