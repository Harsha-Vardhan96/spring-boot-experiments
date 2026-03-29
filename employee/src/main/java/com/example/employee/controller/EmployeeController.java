package com.example.employee.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.employee.entity.EmployeeEntity;
import com.example.employee.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // READ ALL
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public EmployeeEntity getEmployee(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}/{salary}")
    public EmployeeEntity updateSalary(
            @PathVariable Long id,
            @PathVariable double salary) {

        EmployeeEntity emp = service.getEmployeeById(id);
        emp.setEmpSalary(salary);
        return service.updateEmployee(id, emp);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee Deleted";
    }
}
