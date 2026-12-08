/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;

/**
 *
 * @author SATELITE
 */

import java.time.LocalDate;

public abstract class Employee extends Person {
    private static final double STAFF_DISCOUNT = 0.50;

    private final String employeeId;
    private double baseSalary;

    public Employee(String personId, String name, String passportNumber, LocalDate dateOfBirth,
                    String employeeId, double baseSalary) {
        super(personId, name, passportNumber, dateOfBirth);
        if (employeeId == null || employeeId.isBlank())
            throw new IllegalArgumentException("Employee id is required");
        if (baseSalary < 0)
            throw new IllegalArgumentException("Base salary cannot be negative");
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
    }  

    public abstract double calculateSalary();

    @Override
    public String getRole() {
        return "Employee";
    }

    
    @Override
    public double getDiscountRate() {
        return STAFF_DISCOUNT;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0)
            throw new IllegalArgumentException("Base salary cannot be negative");
        this.baseSalary = baseSalary;
    }

    @Override
    public String toString() {
        return super.toString() + ", employeeId=" + employeeId
                + ", salary=" + calculateSalary();
    }
}   
