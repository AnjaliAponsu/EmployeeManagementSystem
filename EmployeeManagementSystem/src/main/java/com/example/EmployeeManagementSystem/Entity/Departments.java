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
@Table(name ="departments")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Departments {
    @Id
    @Column(name = "dept_id")
    private String dept_id;
    private String dept_name;

}
