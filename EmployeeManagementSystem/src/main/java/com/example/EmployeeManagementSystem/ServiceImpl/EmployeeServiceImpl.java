package com.example.EmployeeManagementSystem.ServiceImpl;

import com.example.EmployeeManagementSystem.Entity.EmployeeEntity;
import com.example.EmployeeManagementSystem.Repository.EmployeeRepository;
import com.example.EmployeeManagementSystem.Service.EmployeeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeEntity addEmployee(EmployeeEntity employeeEntity) {
        return employeeRepository.save(employeeEntity);
    }

    @Override
    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public EmployeeEntity updateEmployees(EmployeeEntity employeeEntity, String emp_id) {
        return employeeRepository.findById(emp_id)
                .map(employee -> {
                    employee.setEmp_name(employeeEntity.getEmp_name());
                    employee.setEmail(employeeEntity.getEmail());
                    employee.setCity(employeeEntity.getCity());
                    employee.setDept_id(employeeEntity.getDept_id());
                    employee.setSalary(employeeEntity.getSalary());
                    return employeeRepository.save(employee);
                })
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }

    @Override
    @Transactional
    public void deleteEmployeeById(String emp_id) {
        System.out.println("SDASD "+emp_id);
        employeeRepository.deleteById(emp_id);
    }
}
