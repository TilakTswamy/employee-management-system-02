package com.tilak.ems.dao;

import com.tilak.ems.model.Employee;
import java.util.List;

public interface EmployeeDAO {
    void addEmployee(Employee employee);
    Employee getEmployeeById(int employeeId);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByDepartment(int departmentId);
    void updateEmployee(Employee employee);
    void deleteEmployee(int employeeId);
}
