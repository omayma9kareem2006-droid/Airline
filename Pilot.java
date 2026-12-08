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
public class Pilot extends Employee {
    private static final double RATE_PER_FLIGHT_HOUR = 20.0;

    private final String licenseNumber;
    private int flightHours;

    public Pilot(String personId, String name, String passportNumber, LocalDate dateOfBirth,
                 String employeeId, double baseSalary,
                 String licenseNumber, int flightHours) {
        super(personId, name, passportNumber, dateOfBirth, employeeId, baseSalary);
        if (licenseNumber == null || licenseNumber.isBlank())
            throw new IllegalArgumentException("License number is required");
        if (flightHours < 0)
            throw new IllegalArgumentException("Flight hours cannot be negative");
        this.licenseNumber = licenseNumber;
        this.flightHours = flightHours;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + flightHours * RATE_PER_FLIGHT_HOUR;
    }

    @Override
    public String getRole() {
        return "Pilot";
    }

    /** Adds hours after completing a flight. */
    public void addFlightHours(int hours) {
        if (hours < 0)
            throw new IllegalArgumentException("Hours cannot be negative");
        flightHours += hours;
    }

    public String getLicenseNumber() { 
        return licenseNumber; 
    }
    public int getFlightHours() { 
        return flightHours; 
    }

    @Override
    public String toString() {
        return super.toString() + ", license=" + licenseNumber
                + ", flightHours=" + flightHours;
    }
}
 
