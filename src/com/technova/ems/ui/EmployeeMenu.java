package com.technova.ems.ui;

import com.technova.ems.exception.*;
import com.technova.ems.model.*;
import com.technova.ems.service.EmployeeFactory;
import com.technova.ems.service.EmployeeService;
import com.technova.ems.util.ConsoleReader;
import com.technova.ems.util.IdGenerator;
import com.technova.ems.util.InputValidator;

/**
 * Menu-driven Employee Management module (Section 6 of BRS).
 * Register / Search / View / Update / Remove / Daily Work, all
 * accessible from a single switch-case loop until the user goes back.
 */
public class EmployeeMenu {

    private final EmployeeService employeeService;

    public EmployeeMenu(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("========== EMPLOYEE MANAGEMENT ==========");
            System.out.println("1. Register New Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. View Employee Details");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Employee Daily Work");
            System.out.println("7. Back to Dashboard");
            System.out.println("==========================================");

            int choice = ConsoleReader.readIntInRange("Enter your choice (1-7): ", 1, 7);

            switch (choice) {
                case 1:
                    registerEmployee();
                    break;
                case 2:
                    searchEmployee();
                    break;
                case 3:
                    viewEmployee();
                    break;
                case 4:
                    updateEmployee();
                    break;
                case 5:
                    removeEmployee();
                    break;
                case 6:
                    showDailyWork();
                    break;
                case 7:
                    back = true;
                    System.out.println("Returning to Dashboard...");
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
    }

    // ---------------- FR-005: Employee Registration ----------------
    private void registerEmployee() {
        System.out.println("\n--- Register New Employee ---");
        try {
            String name = ConsoleReader.readNonEmptyString("Employee Name: ");
            InputValidator.validateName(name);

            int age = ConsoleReader.readInt("Age: ");
            InputValidator.validateAge(age);

            Gender gender = chooseFromEnum("Gender", Gender.values());

            String email = ConsoleReader.readNonEmptyString("Email Address: ");
            InputValidator.validateEmail(email);

            String mobile = ConsoleReader.readNonEmptyString("Mobile Number: ");
            InputValidator.validateMobile(mobile);

            Department department = chooseDepartment();
            EmployeeCategory category = chooseEmployeeCategory();

            double salary = ConsoleReader.readDouble("Salary: ");
            InputValidator.validateSalary(salary);

            java.time.LocalDate joiningDate = ConsoleReader.readDate("Joining Date");

            String empId = IdGenerator.nextEmployeeId();

            // Overload 2 of EmployeeFactory.createEmployee(): defaults status to ACTIVE.
            Employee employee = EmployeeFactory.createEmployee(category, empId, name, age, gender,
                    email, mobile, department, salary, joiningDate);

            employeeService.register(employee);

            System.out.println("\nEmployee registered successfully! Assigned Employee ID: " + empId);

        } catch (InvalidInputException | DuplicateEmployeeException e) {
            System.out.println("\nRegistration failed: " + e.getMessage());
        }
    }

    // ---------------- FR-006: Search Employee ----------------
    private void searchEmployee() {
        System.out.println("\n--- Search Employee ---");
        System.out.println("1. By Employee ID");
        System.out.println("2. By Employee Name");
        System.out.println("3. By Email Address");
        System.out.println("4. By Mobile Number");
        int choice = ConsoleReader.readIntInRange("Select search criterion (1-4): ", 1, 4);

        SearchCriteria criteria;
        switch (choice) {
            case 1: criteria = SearchCriteria.EMPLOYEE_ID; break;
            case 2: criteria = SearchCriteria.EMPLOYEE_NAME; break;
            case 3: criteria = SearchCriteria.EMAIL_ADDRESS; break;
            default: criteria = SearchCriteria.MOBILE_NUMBER;
        }

        String value = ConsoleReader.readNonEmptyString("Enter search value: ");

        try {
            Employee[] matches = employeeService.search(criteria, value);
            System.out.println("\nFound " + matches.length + " matching record(s):");
            printTableHeader();
            for (Employee e : matches) {
                System.out.println(e);
            }
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- FR-007: View Employee Details ----------------
    private void viewEmployee() {
        System.out.println("\n--- View Employee Details ---");
        String empId = ConsoleReader.readNonEmptyString("Enter Employee ID: ");
        try {
            Employee e = employeeService.getById(empId);
            System.out.println("\nEmployee ID       : " + e.getEmpId());
            System.out.println("Name              : " + e.getName());
            System.out.println("Age               : " + e.getAge());
            System.out.println("Gender            : " + e.getGender());
            System.out.println("Email             : " + e.getEmail());
            System.out.println("Mobile            : " + e.getMobile());
            System.out.println("Department        : " + e.getDepartment().getDeptName());
            System.out.println("Employee Type     : " + e.getCategory().getTypeName());
            System.out.println("Salary            : " + e.getSalary());
            System.out.println("Joining Date      : " + e.getJoiningDate());
            System.out.println("Employment Status : " + e.getStatus());
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- FR-008: Update Employee ----------------
    private void updateEmployee() {
        System.out.println("\n--- Update Employee ---");
        String empId = ConsoleReader.readNonEmptyString("Enter Employee ID: ");
        try {
            Employee existing = employeeService.getById(empId);
            System.out.println("Editable fields only: Email, Mobile, Department, Salary, Status.");
            System.out.println("(Employee ID and Joining Date cannot be changed.)");

            String email = ConsoleReader.readNonEmptyString(
                    "New Email [" + existing.getEmail() + "]: ");
            String mobile = ConsoleReader.readNonEmptyString(
                    "New Mobile [" + existing.getMobile() + "]: ");
            Department department = chooseDepartment();
            double salary = ConsoleReader.readDouble(
                    "New Salary [" + existing.getSalary() + "]: ");
            EmploymentStatus status = chooseFromEnum("Employment Status", EmploymentStatus.values());

            employeeService.update(empId, email, mobile, department, salary, status);
            System.out.println("\nEmployee updated successfully.");

        } catch (EmployeeNotFoundException | InvalidInputException e) {
            System.out.println("\nUpdate failed: " + e.getMessage());
        }
    }

    // ---------------- FR-009: Remove Employee ----------------
    private void removeEmployee() {
        System.out.println("\n--- Remove Employee ---");
        String empId = ConsoleReader.readNonEmptyString("Enter Employee ID: ");
        try {
            Employee e = employeeService.getById(empId);
            System.out.println("You are about to remove the following record:");
            System.out.println(e);

            boolean confirm = ConsoleReader.readYesNo("Confirm removal?");
            if (confirm) {
                employeeService.remove(empId);
                System.out.println("Employee removed successfully.");
            } else {
                System.out.println("Removal cancelled.");
            }
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- FR-010: Employee Daily Work ----------------
    private void showDailyWork() {
        System.out.println("\n--- Employee Daily Work ---");
        String empId = ConsoleReader.readNonEmptyString("Enter Employee ID: ");
        try {
            Employee e = employeeService.getById(empId);
            // Runtime polymorphism: dailyWork() behaves differently per subclass.
            System.out.println(e.getName() + " (" + e.getCategory().getTypeName() + ") - Daily Work:");
            System.out.println("  " + e.dailyWork());
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- Helper prompts (Business Master Data selection) ----------------
    private Department chooseDepartment() {
        Department[] values = Department.values();
        System.out.println("Select Department:");
        for (int i = 0; i < values.length; i++) {
            System.out.println("  " + (i + 1) + ". " + values[i].getDeptName());
        }
        int choice = ConsoleReader.readIntInRange("Enter choice: ", 1, values.length);
        return values[choice - 1];
    }

    private EmployeeCategory chooseEmployeeCategory() {
        EmployeeCategory[] values = EmployeeCategory.values();
        System.out.println("Select Employee Type:");
        for (int i = 0; i < values.length; i++) {
            System.out.println("  " + (i + 1) + ". " + values[i].getTypeName());
        }
        int choice = ConsoleReader.readIntInRange("Enter choice: ", 1, values.length);
        return values[choice - 1];
    }

    private <T extends Enum<T>> T chooseFromEnum(String label, T[] values) {
        System.out.println("Select " + label + ":");
        for (int i = 0; i < values.length; i++) {
            System.out.println("  " + (i + 1) + ". " + values[i]);
        }
        int choice = ConsoleReader.readIntInRange("Enter choice: ", 1, values.length);
        return values[choice - 1];
    }

    private void printTableHeader() {
        System.out.printf("%-10s %-20s %-5s %-8s %-25s %-15s %-25s %-15s %10s  %-12s %-10s%n",
                "EmpID", "Name", "Age", "Gender", "Email", "Mobile", "Department",
                "Type", "Salary", "Joined", "Status");
    }
}
