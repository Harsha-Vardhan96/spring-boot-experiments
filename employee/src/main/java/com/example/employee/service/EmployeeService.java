package com.example.employee.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.employee.entity.EmployeeEntity;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // READ ALL
    public List<EmployeeEntity> getAllEmployees() {
        return repository.findAll();
    }

    // READ BY ID
    public EmployeeEntity getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public EmployeeEntity updateEmployee(Long id, EmployeeEntity emp) {
        EmployeeEntity existing = repository.findById(id).orElse(null);

        existing.setEmpName(emp.getEmpName());
        existing.setEmpSalary(emp.getEmpSalary());
        existing.setBioInTime(emp.getBioInTime());
        existing.setBioOutTime(emp.getBioOutTime());

        return repository.save(existing);
    }

    // DELETE
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}
