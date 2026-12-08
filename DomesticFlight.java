
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;

/**
 *
 * @author SATELITE
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.time.LocalDateTime;

public class DomesticFlight extends Flight {
    private double domesticTaxRate;

    public DomesticFlight(
            String flightNumber,
            String origin,
            String destination,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            double basePrice,
            FlightStatus status,
            double domesticTaxRate) {
        super(flightNumber, origin, destination, departureTime, arrivalTime, basePrice, status);
        if (domesticTaxRate < 0) {
            throw new IllegalArgumentException("domesticTaxRate must not be negative");
        }
        this.domesticTaxRate = domesticTaxRate;

    }

    @Override
    public double calculatePrice() {
        return getBasePrice() * (1.0 + domesticTaxRate);
    }

    @Override
    public String getFlightType() {
        return "Domestic";
    }

    public double getDomesticTaxRate() {
        return domesticTaxRate;
    }

    public void setDomesticTaxRate(double domesticTaxRate) {
        this.domesticTaxRate = domesticTaxRate;
    }

}
