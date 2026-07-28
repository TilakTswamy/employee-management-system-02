package com.tilak.ems.service;

import com.tilak.ems.dao.DepartmentDAO;
import com.tilak.ems.dao.DepartmentDAOImpl;
import com.tilak.ems.dao.EmployeeDAO;
import com.tilak.ems.dao.EmployeeDAOImpl;
import com.tilak.ems.exception.DepartmentNotFoundException;
import com.tilak.ems.exception.InvalidSalaryException;
import com.tilak.ems.model.Employee;

import java.util.List;

public class EmployeeService {

    private final EmployeeDAO employeeDAO;
    private final DepartmentDAO departmentDAO;

    public EmployeeService() {
        this.employeeDAO = new EmployeeDAOImpl();
        this.departmentDAO = new DepartmentDAOImpl();
    }

    public void addEmployee(Employee employee) {
        validateSalary(employee.getSalary());
        validateDepartmentExists(employee.getDepartmentId());
        employeeDAO.addEmployee(employee);
    }

    public void updateEmployee(Employee employee) {
        validateSalary(employee.getSalary());
        validateDepartmentExists(employee.getDepartmentId());
        employeeDAO.updateEmployee(employee);
    }

    public void deleteEmployee(int employeeId) {
        Employee existing = employeeDAO.getEmployeeById(employeeId);
        if (existing == null) {
            throw new IllegalArgumentException("Employee with ID " + employeeId + " does not exist.");
        }
        employeeDAO.deleteEmployee(employeeId);
    }

    public Employee getEmployeeById(int employeeId) {
        return employeeDAO.getEmployeeById(employeeId);
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    public List<Employee> getEmployeesByDepartment(int departmentId) {
        validateDepartmentExists(departmentId);
        return employeeDAO.getEmployeesByDepartment(departmentId);
    }

    private void validateSalary(double salary) {
        if (salary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative: " + salary);
        }
    }

    private void validateDepartmentExists(int departmentId) {
        if (departmentDAO.getDepartmentById(departmentId) == null) {
            throw new DepartmentNotFoundException("Department with ID " + departmentId + " does not exist.");
        }
    }
}