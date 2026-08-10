package com.technova.ems.model;

import java.time.LocalDate;

/**
 * Abstract base class representing an Employee (Section 6.1 of BRS).
 *
 * Demonstrates:
 *  - Encapsulation (private fields with controlled access)
 *  - Abstraction (abstract dailyWork() implemented differently per type)
 *  - final fields for Employee ID and Joining Date, which the BRS
 *    states shall never be modified after creation (FR-008).
 */
public abstract class Employee {

    private final String empId;
    private String name;
    private int age;
    private Gender gender;
    private String email;
    private String mobile;
    private Department department;
    private final EmployeeCategory category;
    private double salary;
    private final LocalDate joiningDate;
    private EmploymentStatus status;

    protected Employee(String empId, String name, int age, Gender gender, String email,
                        String mobile, Department department, EmployeeCategory category,
                        double salary, LocalDate joiningDate, EmploymentStatus status) {
        this.empId = empId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.mobile = mobile;
        this.department = department;
        this.category = category;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.status = status;
    }

    // ---- Non-editable fields (Employee ID & Joining Date - FR-008) ----
    public String getEmpId() {
        return empId;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    // ---- Read-only descriptive fields (not editable per FR-008) ----
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public EmployeeCategory getCategory() {
        return category;
    }

    // ---- Editable fields (FR-008: Email, Mobile, Department, Salary, Status) ----
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // ---- Multithreading Assignment support (Tasks 3-5) ----
    // These three methods perform the identical "salary = salary + amount"
    // operation with three different locking strategies, so the Multithreading
    // Demo module can show the race condition and both ways of fixing it
    // without touching setSalary() used by the rest of the application.

    /** Deliberately UNSYNCHRONIZED increment - used only to demonstrate a race condition (Task 3). */
    public void incrementSalaryUnsafe(double amount) {
        salary = salary + amount;
    }

    /** Synchronized METHOD (object-level lock) - fixes the race condition (Task 4). */
    public synchronized void incrementSalarySafe(double amount) {
        salary = salary + amount;
    }

    /** Synchronized BLOCK using an explicit object lock (Task 5). */
    public void incrementSalarySafeBlock(double amount) {
        synchronized (this) {
            salary = salary + amount;
        }
    }

    public EmploymentStatus getStatus() {
        return status;
    }

    public void setStatus(EmploymentStatus status) {
        this.status = status;
    }

    /**
     * Abstraction / runtime polymorphism (FR-010): each employee category
     * shows its own representative day-to-day responsibilities.
     */
    public abstract String dailyWork();

    @Override
    public String toString() {
        return String.format(
                "%-10s %-20s %-5d %-8s %-25s %-15s %-25s %-15s %10.2f  %-12s %-10s",
                empId, name, age, gender, email, mobile, department.getDeptName(),
                category.getTypeName(), salary, joiningDate, status);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return this.empId.equalsIgnoreCase(other.empId);
    }

    @Override
    public int hashCode() {
        return empId.toLowerCase().hashCode();
    }
}
