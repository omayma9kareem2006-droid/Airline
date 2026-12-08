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

public class InternationalFlight extends Flight {
    private boolean visaRequired;
    private double internationalFee;

    public InternationalFlight(
            String flightNumber,
            String origin,
            String destination,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            double basePrice,
            FlightStatus status,
            boolean visaRequired,
            double internationalFee) {
        super(flightNumber, origin, destination, departureTime, arrivalTime, basePrice, status);
        if (internationalFee < 0) {
            throw new IllegalArgumentException("internationalFee must not be negative");
        }
        this.visaRequired = visaRequired;
        this.internationalFee = internationalFee;
    }

    @Override
    public double calculatePrice() {
        return getBasePrice() + internationalFee;
    }

    @Override
    public String getFlightType() {
        return "International";
    }

    public boolean isVisaRequired() {
        return visaRequired;
    }

    public void setVisaRequired(boolean visaRequired) {
        this.visaRequired = visaRequired;
    }

    public double getInternationalFee() {
        return internationalFee;
    }

    public void setInternationalFee(double internationalFee) {
        this.internationalFee = internationalFee;
    }

}
