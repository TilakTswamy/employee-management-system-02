Employee Management System

A console-based Employee Management System built with Core Java, JDBC, and MySQL, following a layered architecture (Model–DAO–Service) with proper validation and exception handling.

Features
Add, view, update, and delete employees
View employees filtered by department
View all departments
Input validation (e.g., salary cannot be negative)
Custom exceptions for business rule violations (invalid salary, non-existent department)
Persistent storage via MySQL
Tech Stack
Language: Core Java (JDK 17)
Database: MySQL
Connectivity: JDBC
Build Tool: Maven
Architecture: Layered (Model → DAO → Service → Main), DAO Design Pattern
Concepts Demonstrated
Object-Oriented Programming (Encapsulation, Interfaces)
DAO Design Pattern (interface + implementation separation)
JDBC with PreparedStatement (SQL injection prevention)
Custom checked/unchecked exceptions for business validation
Externalized configuration (DB credentials kept out of source code)
Try-with-resources for safe connection handling
Project Structure
src/main/java/com/tilak/ems/
├── model/       → Employee.java, Department.java
├── dao/         → EmployeeDAO, DepartmentDAO (interfaces + implementations)
├── service/     → EmployeeService.java (business logic & validation)
├── util/        → DBConnection.java (JDBC connection handling)
├── exception/   → Custom exceptions
└── Main.java    → Console menu, application entry point
Database Schema
sql
CREATE TABLE department (
    department_id INT PRIMARY KEY AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL
);

CREATE TABLE employee (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    designation VARCHAR(100),
    salary DOUBLE NOT NULL CHECK (salary >= 0),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES department(department_id)
);
How to Run
Prerequisites
JDK 17
Maven
MySQL Server
Setup
Clone the repository
   git clone <your-repo-url>
Create the database and tables using the schema above (or run database/schema.sql)
Create src/main/resources/db.properties with your own credentials:
   db.url=jdbc:mysql://localhost:3306/employee_management_db
   db.username=root
   db.password=your_password_here
Build the project
   mvn compile
Run Main.java
Sample Output
===== EMPLOYEE MANAGEMENT SYSTEM =====
1. Add Employee
2. View All Employees
3. View Employee by ID
4. Update Employee
5. Delete Employee
6. View Employees by Department
7. View All Departments
0. Exit
Future Improvements
Add a GUI (JavaFX/Swing) or web frontend
Connection pooling (HikariCP) instead of per-call connections
Unit testing with JUnit + Mockito
Author

Tilak — B.E. Electronics and Communication Engineering, PES College of Engineering, Mandya