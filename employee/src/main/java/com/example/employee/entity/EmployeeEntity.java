package com.example.employee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empID;

    private String empName;
    private double empSalary;
    private String bioInTime;
    private String bioOutTime;

    public Long getEmpID() {
        return empID;
    }

    public void setEmpID(Long empID) {
        this.empID = empID;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(double empSalary) {
        this.empSalary = empSalary;
    }

    public String getBioInTime() {
        return bioInTime;
    }

    public void setBioInTime(String bioInTime) {
        this.bioInTime = bioInTime;
    }

    public String getBioOutTime() {
        return bioOutTime;
    }

    public void setBioOutTime(String bioOutTime) {
        this.bioOutTime = bioOutTime;
    }
}
