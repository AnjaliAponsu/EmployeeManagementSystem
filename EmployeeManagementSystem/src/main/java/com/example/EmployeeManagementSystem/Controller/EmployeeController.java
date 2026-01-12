package com.example.EmployeeManagementSystem.Controller;

import com.example.EmployeeManagementSystem.Entity.EmployeeEntity;
import com.example.EmployeeManagementSystem.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("http://localhost:3000/")
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
    @Autowired
     private EmployeeService employeeService;

     @GetMapping("/getAllEmployees")
     public ResponseEntity<List<EmployeeEntity>> getAllEmployees(){
         return new ResponseEntity<>(employeeService.getAllEmployees(), HttpStatus.OK);
     }

    @PostMapping("/addEmployee")
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employeeEntity){
        return employeeService.addEmployee(employeeEntity);
    }
    @PutMapping("/updateEmployee/{emp_id}")
    public EmployeeEntity updateEmployee(@RequestBody EmployeeEntity employeeEntity, @PathVariable String emp_id){
        return employeeService.updateEmployees(employeeEntity, emp_id);
    }

    @DeleteMapping("/deleteEmployee/{emp_id}")
    public void deleteEmployee(@PathVariable String emp_id){
        employeeService.deleteEmployeeById(emp_id);
    }

}
