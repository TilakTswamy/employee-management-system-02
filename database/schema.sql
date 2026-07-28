CREATE DATABASE IF NOT EXISTS employee_management_db;

USE employee_management_db;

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

INSERT INTO department (department_name) VALUES ('IT'), ('HR'), ('Finance');