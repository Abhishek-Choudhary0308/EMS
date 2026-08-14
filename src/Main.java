import java.sql.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    static final String URL =
            "jdbc:mysql://localhost:3306/employee_training_db";

    static final String USER = "root";
    static final String PASSWORD = "root";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database connected successfully!");

            while (true) {

                System.out.println("\n=================================");
                System.out.println("       EMPLOYEE MANAGEMENT");
                System.out.println("=================================");
                System.out.println("1. View All Employees");
                System.out.println("2. Find Employee By ID");
                System.out.println("3. Add Employee");
                System.out.println("4. Update Employee Salary");
                System.out.println("5. Delete Employee");
                System.out.println("6. Search By Department");
                System.out.println("7. Search By Name");
                System.out.println("8. Search By Salary Range");
                System.out.println("9. View Active Employees");
                System.out.println("10. View HR Employees");
                System.out.println("11. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // =====================================
                    // 1. SELECT ALL EMPLOYEES
                    // =====================================

                    case 1:

                        String selectAll =
                                "SELECT * FROM employee";

                        PreparedStatement ps1 =
                                con.prepareStatement(selectAll);

                        ResultSet rs1 =
                                ps1.executeQuery();

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt("employee_id") + " | " +
                                            rs1.getString("first_name") + " | " +
                                            rs1.getString("last_name") + " | " +
                                            rs1.getString("email") + " | " +
                                            rs1.getString("phone_number") + " | " +
                                            rs1.getInt("age") + " | " +
                                            rs1.getLong("identification_number") + " | " +
                                            rs1.getInt("experience_years") + " | " +
                                            rs1.getBigDecimal("performance_rating") + " | " +
                                            rs1.getBigDecimal("salary") + " | " +
                                            rs1.getBigDecimal("bonus") + " | " +
                                            rs1.getString("gender") + " | " +
                                            rs1.getBoolean("active") + " | " +
                                            rs1.getString("designation") + " | " +
                                            rs1.getInt("department_id") + " | " +
                                            rs1.getString("employment_type") + " | " +
                                            rs1.getDate("date_of_birth") + " | " +
                                            rs1.getDate("joining_date") + " | " +
                                            rs1.getString("address") + " | " +
                                            rs1.getString("remarks") + " | " +
                                            rs1.getString("manager_name") + " | " +
                                            rs1.getTimestamp("created_at")
                            );
                        }

                        rs1.close();
                        ps1.close();

                        break;


                    // =====================================
                    // 2. FIND EMPLOYEE BY ID3
                    // =====================================

                    case 2:

                        System.out.print("Enter employee ID: ");
                        int employeeId = sc.nextInt();

                        String findById =
                                "SELECT * FROM employee " +
                                        "WHERE employee_id = ?";

                        PreparedStatement ps2 =
                                con.prepareStatement(findById);

                        ps2.setInt(1, employeeId);

                        ResultSet rs2 =
                                ps2.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    "Employee ID : " +
                                            rs2.getInt("employee_id"));

                            System.out.println(
                                    "Name : " +
                                            rs2.getString("first_name")
                                            + " " +
                                            rs2.getString("last_name"));

                            System.out.println(
                                    "Email : " +
                                            rs2.getString("email"));

                            System.out.println(
                                    "Phone : " +
                                            rs2.getString("phone_number"));

                            System.out.println(
                                    "Salary : " +
                                            rs2.getBigDecimal("salary"));

                            System.out.println(
                                    "Designation : " +
                                            rs2.getString("designation"));

                        } else {

                            System.out.println(
                                    "Employee not found.");
                        }

                        rs2.close();
                        ps2.close();

                        break;


                    // =====================================
                    // 3. INSERT EMPLOYEE
                    // =====================================

                    case 3:

                        System.out.print("First name: ");
                        String firstName = sc.nextLine();

                        System.out.print("Last name: ");
                        String lastName = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Phone number: ");
                        String phone = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();

                        System.out.print("Identification number: ");
                        long identificationNumber = sc.nextLong();

                        System.out.print("Experience years: ");
                        int experienceYears = sc.nextInt();

                        System.out.print("Performance rating: ");
                        BigDecimal performanceRating =
                                sc.nextBigDecimal();

                        System.out.print("Salary: ");
                        BigDecimal salary =
                                sc.nextBigDecimal();

                        System.out.print("Bonus: ");
                        BigDecimal bonus =
                                sc.nextBigDecimal();

                        sc.nextLine();

                        System.out.print("Gender: ");
                        String gender = sc.nextLine();

                        System.out.print("Active (true/false): ");
                        boolean active = sc.nextBoolean();

                        sc.nextLine();

                        System.out.print("Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Department ID: ");
                        int departmentId = sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                                "Employment Type " +
                                        "(FULL_TIME/PART_TIME/CONTRACT): ");

                        String employmentType =
                                sc.nextLine();

                        System.out.print(
                                "Date of birth (yyyy-mm-dd): ");

                        Date dateOfBirth =
                                Date.valueOf(sc.nextLine());

                        System.out.print(
                                "Joining date (yyyy-mm-dd): ");

                        Date joiningDate =
                                Date.valueOf(sc.nextLine());

                        System.out.print("Address: ");
                        String address = sc.nextLine();

                        System.out.print("Remarks: ");
                        String remarks = sc.nextLine();

                        System.out.print("Manager name: ");
                        String managerName = sc.nextLine();


                        String insertSql =
                                "INSERT INTO employee " +
                                        "(first_name, last_name, email, " +
                                        "phone_number, age, " +
                                        "identification_number, " +
                                        "experience_years, " +
                                        "performance_rating, salary, bonus, " +
                                        "gender, active, designation, " +
                                        "department_id, employment_type, " +
                                        "date_of_birth, joining_date, " +
                                        "address, remarks, manager_name) " +

                                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
                                        "?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";


                        PreparedStatement ps3 =
                                con.prepareStatement(insertSql);

                        ps3.setString(1, firstName);
                        ps3.setString(2, lastName);
                        ps3.setString(3, email);
                        ps3.setString(4, phone);
                        ps3.setInt(5, age);
                        ps3.setLong(6, identificationNumber);
                        ps3.setInt(7, experienceYears);
                        ps3.setBigDecimal(8, performanceRating);
                        ps3.setBigDecimal(9, salary);
                        ps3.setBigDecimal(10, bonus);
                        ps3.setString(11, gender);
                        ps3.setBoolean(12, active);
                        ps3.setString(13, designation);
                        ps3.setInt(14, departmentId);
                        ps3.setString(15, employmentType);
                        ps3.setDate(16, dateOfBirth);
                        ps3.setDate(17, joiningDate);
                        ps3.setString(18, address);
                        ps3.setString(19, remarks);
                        ps3.setString(20, managerName);

                        int inserted =
                                ps3.executeUpdate();

                        System.out.println(
                                "Rows inserted: " + inserted);

                        ps3.close();

                        break;


                    // =====================================
                    // 4. UPDATE SALARY
                    // =====================================

                    case 4:

                        System.out.print(
                                "Enter employee ID: ");

                        int updateId =
                                sc.nextInt();

                        System.out.print(
                                "Enter new salary: ");

                        BigDecimal newSalary =
                                sc.nextBigDecimal();

                        String updateSql =
                                "UPDATE employee " +
                                        "SET salary = ? " +
                                        "WHERE employee_id = ?";

                        PreparedStatement ps4 =
                                con.prepareStatement(updateSql);

                        ps4.setBigDecimal(1, newSalary);
                        ps4.setInt(2, updateId);

                        int updated =
                                ps4.executeUpdate();

                        System.out.println(
                                "Rows updated: " + updated);

                        ps4.close();

                        break;


                    // =====================================
                    // 5. DELETE
                    // =====================================

                    case 5:

                        System.out.print(
                                "Enter employee ID to delete: ");

                        int deleteId =
                                sc.nextInt();

                        String deleteSql =
                                "DELETE FROM employee " +
                                        "WHERE employee_id = ?";

                        PreparedStatement ps5 =
                                con.prepareStatement(deleteSql);

                        ps5.setInt(1, deleteId);

                        int deleted =
                                ps5.executeUpdate();

                        System.out.println(
                                "Rows deleted: " + deleted);

                        ps5.close();

                        break;


                    // =====================================
                    // 6. SEARCH BY DEPARTMENT
                    // =====================================

                    case 6:

                        System.out.print(
                                "Enter department ID: ");

                        int searchDepartment =
                                sc.nextInt();

                        String departmentSql =
                                "SELECT employee_id, " +
                                        "first_name, last_name, salary " +
                                        "FROM employee " +
                                        "WHERE department_id = ? " +
                                        "ORDER BY salary DESC";

                        PreparedStatement ps6 =
                                con.prepareStatement(
                                        departmentSql);

                        ps6.setInt(1, searchDepartment);

                        ResultSet rs6 =
                                ps6.executeQuery();

                        while (rs6.next()) {

                            System.out.println(
                                    rs6.getInt("employee_id")
                                            + " | " +
                                            rs6.getString("first_name")
                                            + " " +
                                            rs6.getString("last_name")
                                            + " | Salary: " +
                                            rs6.getBigDecimal("salary")
                            );
                        }

                        rs6.close();
                        ps6.close();

                        break;


                    // =====================================
                    // 7. SEARCH BY NAME
                    // =====================================

                    case 7:

                        System.out.print(
                                "Enter employee name: ");

                        String searchName =
                                sc.nextLine();

                        String nameSql =
                                "SELECT employee_id, " +
                                        "first_name, last_name, email " +
                                        "FROM employee " +
                                        "WHERE first_name LIKE ? " +
                                        "OR last_name LIKE ?";

                        PreparedStatement ps7 =
                                con.prepareStatement(nameSql);

                        ps7.setString(
                                1,
                                "%" + searchName + "%");

                        ps7.setString(
                                2,
                                "%" + searchName + "%");

                        ResultSet rs7 =
                                ps7.executeQuery();

                        while (rs7.next()) {

                            System.out.println(
                                    rs7.getInt("employee_id")
                                            + " | " +
                                            rs7.getString("first_name")
                                            + " " +
                                            rs7.getString("last_name")
                                            + " | " +
                                            rs7.getString("email")
                            );
                        }

                        rs7.close();
                        ps7.close();

                        break;


                    // =====================================
                    // 8. SALARY RANGE
                    // =====================================

                    case 8:

                        System.out.print(
                                "Enter minimum salary: ");

                        BigDecimal minSalary =
                                sc.nextBigDecimal();

                        System.out.print(
                                "Enter maximum salary: ");

                        BigDecimal maxSalary =
                                sc.nextBigDecimal();

                        String salarySql =
                                "SELECT employee_id, " +
                                        "first_name, last_name, salary " +
                                        "FROM employee " +
                                        "WHERE salary BETWEEN ? AND ? " +
                                        "ORDER BY salary";

                        PreparedStatement ps8 =
                                con.prepareStatement(salarySql);

                        ps8.setBigDecimal(1, minSalary);
                        ps8.setBigDecimal(2, maxSalary);

                        ResultSet rs8 =
                                ps8.executeQuery();

                        while (rs8.next()) {

                            System.out.println(
                                    rs8.getInt("employee_id")
                                            + " | " +
                                            rs8.getString("first_name")
                                            + " " +
                                            rs8.getString("last_name")
                                            + " | Salary: " +
                                            rs8.getBigDecimal("salary")
                            );
                        }

                        rs8.close();
                        ps8.close();

                        break;


                    // =====================================
                    // 9. ACTIVE EMPLOYEES
                    // =====================================

                    case 9:

                        String activeSql =
                                "SELECT employee_id, " +
                                        "first_name, last_name, " +
                                        "designation, salary " +
                                        "FROM employee " +
                                        "WHERE active = ?";

                        PreparedStatement ps9 =
                                con.prepareStatement(activeSql);

                        ps9.setBoolean(1, true);

                        ResultSet rs9 =
                                ps9.executeQuery();

                        while (rs9.next()) {

                            System.out.println(
                                    rs9.getInt("employee_id")
                                            + " | " +
                                            rs9.getString("first_name")
                                            + " " +
                                            rs9.getString("last_name")
                                            + " | " +
                                            rs9.getString("designation")
                                            + " | Salary: " +
                                            rs9.getBigDecimal("salary")
                            );
                        }

                        rs9.close();
                        ps9.close();

                        break;


                    // =====================================
                    // 10. HR EMPLOYEES
                    // =====================================

                    case 10:

                        String hrSql =
                                "SELECT e.employee_id, " +
                                        "e.first_name, " +
                                        "e.last_name, " +
                                        "e.salary " +
                                        "FROM employee e " +
                                        "JOIN department d " +
                                        "ON e.department_id = " +
                                        "d.department_id " +
                                        "WHERE d.department_name = ?";

                        PreparedStatement ps10 =
                                con.prepareStatement(hrSql);

                        ps10.setString(1, "HR");

                        ResultSet rs10 =
                                ps10.executeQuery();

                        while (rs10.next()) {

                            System.out.println(
                                    rs10.getInt("employee_id")
                                            + " | " +
                                            rs10.getString("first_name")
                                            + " " +
                                            rs10.getString("last_name")
                                            + " | Salary: " +
                                            rs10.getBigDecimal("salary")
                            );
                        }

                        rs10.close();
                        ps10.close();

                        break;


                    // =====================================
                    // 11. EXIT
                    // =====================================

                    case 11:

                        con.close();

                        System.out.println(
                                "Database connection closed.");

                        System.out.println(
                                "Program terminated.");

                        return;


                    default:

                        System.out.println(
                                "Invalid choice!");
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}