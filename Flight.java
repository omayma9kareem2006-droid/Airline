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

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Flight implements Comparable<Flight> ,Priceable{
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double basePrice;
    private FlightStatus status;
    private final List<Seat> seats=new ArrayList<>(); 
    private final List<Employee> crew =new ArrayList<>();
    public Flight(
            String flightNumber,
            String origin,
            String destination,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            double basePrice,
            FlightStatus status
    ){
        if (flightNumber == null) {
            throw new IllegalArgumentException("flightNumber must not be null");
        }
        this.flightNumber = flightNumber;

        if (origin == null) {
            throw new IllegalArgumentException("origin must not be null");
        }
        this.origin = origin;
        
        if (destination == null) {
            throw new IllegalArgumentException("destination must not be null");
        }
        this.destination= destination;
        if (departureTime == null) {
            throw new IllegalArgumentException("departureTime must not be null");
        }
        this.departureTime = departureTime;
        if (arrivalTime == null) {
            throw new IllegalArgumentException("arrivalTime must not be null");
        }
        this.arrivalTime = arrivalTime;

        if (basePrice < 0) {
        throw new IllegalArgumentException("basePrice must not be negative");
        }
        this.basePrice = basePrice;

        if (status == null) {
            this.status = FlightStatus.SCHEDULED;
        } 
        else {
            this.status = status;
        }
    
    }
    
    @Override
    public abstract double calculatePrice();

    public abstract String getFlightType();

    public Duration getDuration() {
        return Duration.between(departureTime, arrivalTime);
    }

    public void addSeat(Seat s) {
        if (s != null) {
            seats.add(s);
        }
    }
    
    public List<Seat> findAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat != null && seat.isAvailable()) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }
    
        @Override
    public int compareTo(Flight other) {
        if (other == null) {
            throw new IllegalArgumentException("Other flight cannot be null");
        }
        return this.flightNumber.compareTo(other.flightNumber);
    }
    
    @Override
    public String toString() {
        return "[" + getFlightType() + "] " + flightNumber
                + " (" + origin + " -> " + destination + ")"
                + " | Departure: " + departureTime
                + " | Arrival: " + arrivalTime
                + " | Status: " + status
                + " | Price: " + getPrice();
    }
    
    public void addCrewMember(Employee e)
    {
        if(e != null)
        {
            crew.add(e);
        }
    }
    
    public List<Employee> getCrew()
    {
        return crew;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if(flightNumber == null)
        {
            throw new IllegalArgumentException("flightNumber must not be null");
        }
        this.flightNumber = flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
       this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
         this.arrivalTime = arrivalTime;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("basePrice must not be negative");
        }
        this.basePrice = basePrice;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        if (status == null) {
               this.status = FlightStatus.SCHEDULED;
           } 
        else {
               this.status = status;
        }
    }
    
    public List<Seat> getSeats() {
    return seats;
    }
    
    public double getPrice() {
        return calculatePrice();
    }

}
    
    
    
    
    

