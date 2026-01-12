package com.example.EmployeeManagementSystem.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name ="employee_audit")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Employee_audit {
    @Id
    @Column(name= "audit_id")
    private int audit_id;
    private int emp_id;
    private String action_type;
    private Date action_time;
    private String details;
}
