package com.example.EmployeeManagementSystem.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="employees")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EmployeeEntity {
    @Id

    @Column(name = "emp_id")
    private Integer empId;
    private String emp_name;
    private String email ;
    private String city ;
    private String dept_id;
    private float salary;

}
