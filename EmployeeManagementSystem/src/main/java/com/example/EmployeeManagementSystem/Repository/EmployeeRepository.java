package com.example.EmployeeManagementSystem.Repository;

import com.example.EmployeeManagementSystem.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,String> {
    Optional<EmployeeEntity> findById(String emp_id);
}
