package com.tilak.ems.dao;

import com.tilak.ems.model.Department;
import java.util.List;

public interface DepartmentDAO {
    void addDepartment(Department department);
    Department getDepartmentById(int departmentId);
    List<Department> getAllDepartments();
    void updateDepartment(Department department);
    void deleteDepartment(int departmentId);
}