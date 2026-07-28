package com.tilak.ems;

import com.tilak.ems.exception.DepartmentNotFoundException;
import com.tilak.ems.exception.InvalidSalaryException;
import com.tilak.ems.model.Department;
import com.tilak.ems.model.Employee;
import com.tilak.ems.service.EmployeeService;
import com.tilak.ems.dao.DepartmentDAO;
import com.tilak.ems.dao.DepartmentDAOImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final EmployeeService employeeService = new EmployeeService();
    private static final DepartmentDAO departmentDAO = new DepartmentDAOImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> viewEmployeeById();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> viewEmployeesByDepartment();
                case 7 -> viewAllDepartments();
                case 0 -> {
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. View Employee by ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. View Employees by Department");
        System.out.println("7. View All Departments");
        System.out.println("0. Exit");
    }

    private static void addEmployee() {
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter designation: ");
            String designation = scanner.nextLine();
            double salary = readDouble("Enter salary: ");
            int deptId = readInt("Enter department ID: ");

            Employee employee = new Employee(0, name, designation, salary, deptId);
            employeeService.addEmployee(employee);

        } catch (InvalidSalaryException | DepartmentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            employees.forEach(System.out::println);
        }
    }

    private static void viewEmployeeById() {
        int id = readInt("Enter employee ID: ");
        Employee employee = employeeService.getEmployeeById(id);
        System.out.println(employee != null ? employee : "Employee not found.");
    }

    private static void updateEmployee() {
        try {
            int id = readInt("Enter employee ID to update: ");
            Employee existing = employeeService.getEmployeeById(id);
            if (existing == null) {
                System.out.println("Employee not found.");
                return;
            }
            System.out.print("Enter new name: ");
            String name = scanner.nextLine();
            System.out.print("Enter new designation: ");
            String designation = scanner.nextLine();
            double salary = readDouble("Enter new salary: ");
            int deptId = readInt("Enter new department ID: ");

            Employee updated = new Employee(id, name, designation, salary, deptId);
            employeeService.updateEmployee(updated);

        } catch (InvalidSalaryException | DepartmentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteEmployee() {
        try {
            int id = readInt("Enter employee ID to delete: ");
            employeeService.deleteEmployee(id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewEmployeesByDepartment() {
        try {
            int deptId = readInt("Enter department ID: ");
            List<Employee> employees = employeeService.getEmployeesByDepartment(deptId);
            if (employees.isEmpty()) {
                System.out.println("No employees found in this department.");
            } else {
                employees.forEach(System.out::println);
            }
        } catch (DepartmentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllDepartments() {
        List<Department> departments = departmentDAO.getAllDepartments();
        departments.forEach(System.out::println);
    }

    // Helper methods for safe input reading
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
