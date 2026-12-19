/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SATELITE
 */
//package com.mycompany.airlinereservationsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Builds a ready-to-use ReservationSystem with an airline, flights, seats and
 * passengers.
 * Passengers are registered in this order: Sara (Standard), Omar (Silver),
 * Layla (Gold).
 */
public final class SampleData {

        private SampleData() {
        }

        public static ReservationSystem createSystem() {
                ReservationSystem system = new ReservationSystem();
                LocalDateTime now = LocalDateTime.now();

                // Flights are created in a mixed order on purpose, so the sorting demo is
                // visible.
                Flight ms300 = new InternationalFlight("MS300", "Cairo", "Dubai",
                                now.plusDays(10), now.plusDays(10).plusHours(3),
                                400.0, FlightStatus.SCHEDULED, true, 150.0);

                Flight ms100 = new DomesticFlight("MS100", "Cairo", "Luxor",
                                now.plusDays(5), now.plusDays(5).plusHours(1),
                                80.0, FlightStatus.SCHEDULED, 0.14);

                Flight ms200 = new InternationalFlight("MS200", "Cairo", "Dubai",
                                now.plusDays(20), now.plusDays(20).plusHours(3),
                                350.0, FlightStatus.SCHEDULED, true, 150.0);

                // Departs in 1 day: a confirmed booking on it can NOT be cancelled (3-day
                // rule).
                Flight ms050 = new DomesticFlight("MS050", "Cairo", "Aswan",
                                now.plusDays(1), now.plusDays(1).plusHours(2),
                                90.0, FlightStatus.SCHEDULED, 0.14);

                addSeats(ms300);
                addSeats(ms100);
                addSeats(ms200);
                addSeats(ms050);

                Airline airline = new Airline("SkyJet Egypt", "SJ");
                airline.addFlight(ms300); // flights must be added BEFORE system.addAirline(...)
                airline.addFlight(ms100);
                airline.addFlight(ms200);
                airline.addFlight(ms050);
                system.addAirline(airline);

                system.registerPassenger(new Passenger("P0001", "Sara",
                                "A1234567", LocalDate.of(2000, 5, 12), 0)); // Standard
                system.registerPassenger(new Passenger("P0002", "Omar",
                                "B7654321", LocalDate.of(1995, 3, 8), 1500)); // Silver
                system.registerPassenger(new Passenger("P0003", "Layla",
                                "C1122334", LocalDate.of(1990, 11, 30), 6000)); // Gold

                return system;
        }

        // 2 economy + 1 business + 1 first class seat for every flight
        private static void addSeats(Flight flight) {
                flight.addSeat(new EconomySeat("1A", false));
                flight.addSeat(new EconomySeat("1B", true));
                flight.addSeat(new BusinessSeat("B1", true));
                flight.addSeat(new FirstClassSeat("F1", true));
        }
}
