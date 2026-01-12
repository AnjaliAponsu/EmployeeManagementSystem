package com.example.EmployeeManagementSystem.Service;

import com.example.EmployeeManagementSystem.Entity.EmployeeEntity;
import com.example.EmployeeManagementSystem.Repository.EmployeeRepository;


import java.util.List;

public interface EmployeeService {
    EmployeeEntity addEmployee(EmployeeEntity employeeEntity);
    List<EmployeeEntity> getAllEmployees();
    EmployeeEntity updateEmployees (EmployeeEntity employeeEntity, String emp_id);
    void deleteEmployeeById(String emp_id);
}
