package com.tilak.ems.dao;

import com.tilak.ems.model.Department;
import com.tilak.ems.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAOImpl implements DepartmentDAO {

    @Override
    public void addDepartment(Department department) {
        String sql = "INSERT INTO department (department_name) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, department.getDepartmentName());
            stmt.executeUpdate();
            System.out.println("Department added successfully.");

        } catch (SQLException e) {
            System.out.println("Error adding department: " + e.getMessage());
        }
    }

    @Override
    public Department getDepartmentById(int departmentId) {
        String sql = "SELECT * FROM department WHERE department_id = ?";
        Department department = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, departmentId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                department = new Department(
                        rs.getInt("department_id"),
                        rs.getString("department_name")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching department: " + e.getMessage());
        }
        return department;
    }

    @Override
    public List<Department> getAllDepartments() {
        String sql = "SELECT * FROM department";
        List<Department> departments = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                departments.add(new Department(
                        rs.getInt("department_id"),
                        rs.getString("department_name")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching departments: " + e.getMessage());
        }
        return departments;
    }

    @Override
    public void updateDepartment(Department department) {
        String sql = "UPDATE department SET department_name = ? WHERE department_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, department.getDepartmentName());
            stmt.setInt(2, department.getDepartmentId());
            stmt.executeUpdate();
            System.out.println("Department updated successfully.");

        } catch (SQLException e) {
            System.out.println("Error updating department: " + e.getMessage());
        }
    }

    @Override
    public void deleteDepartment(int departmentId) {
        String sql = "DELETE FROM department WHERE department_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, departmentId);
            stmt.executeUpdate();
            System.out.println("Department deleted successfully.");

        } catch (SQLException e) {
            System.out.println("Error deleting department: " + e.getMessage());
        }
    }
}