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
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Objects;

public class Booking implements Cancellable {
    private String bookingId;
    private ZonedDateTime bookingDate;
    private BookingStatus status;
    private Passenger passenger;
    private Flight flight;
    private Seat seat;

    // -------------------- Constructor---------------------------
    public Booking(String bookingId, Passenger passenger, Flight flight, Seat seat) {
        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("Booking ID cannot be empty");
        }
        this.bookingId = bookingId;
        this.passenger = Objects.requireNonNull(passenger, "Passenger cannot be null");
        this.flight = Objects.requireNonNull(flight, "Flight cannot be null");
        this.seat = Objects.requireNonNull(seat, "Seat cannot be null");
        this.bookingDate = ZonedDateTime.now();
        this.status = BookingStatus.PENDING;
    }

    // -------------------- Getters ---------------------------
    public String getBookingId() {
        return bookingId;
    }

    public ZonedDateTime getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public Seat getSeat() {
        return seat;
    }

    // -------------------Methods-----------------------
    public String getBookingInfo() {
        return "Booking ID: " + bookingId + "\n" +
                "Booking Date: " + bookingDate + "\n" +
                "Status: " + status + "\n" +
                "Passenger: " + passenger + "\n" +
                "Flight: " + flight + "\n" +
                "Seat: " + seat;
    }

  /*  public BookingResult confirm() {
        if (status == BookingStatus.PENDING) {
            status = BookingStatus.CONFIRMED;
            return new BookingResult(true, "Booking confirmed successfully.");
        } else if (status == BookingStatus.CONFIRMED) {
            return new BookingResult(false, "Booking is already confirmed.");
        } else {
            return new BookingResult(false, "Booking cannot be confirmed. Current status: " + status);
        }
    }*/
    // غيرتها علشان كدة هي بس بتغير ال  statues بتاعت الكرسي بس من غير ما تحجزة فعليا 
    // و كدة بتخلي اتنين ينفع يحجزة نفس الكرسي عادي
    // المفروض دي حاجة جديدة صلحتها و عملت الclass الجديد seatUnailable 
    public BookingResult confirm() {
    if (status != BookingStatus.PENDING) {
        return new BookingResult(false, "Booking cannot be confirmed. Current status: " + status);
    }
    try {
        seat.reserve();
        status = BookingStatus.CONFIRMED;
        return new BookingResult(true, "Booking confirmed successfully.");
    } catch (SeatUnavailableException e) {
        return new BookingResult(false, e.getMessage());
    }
}

    public boolean isCancellable() {
        if (status == BookingStatus.PENDING)
            return true;
        if (status == BookingStatus.CANCELLED)
            return false;

        LocalDateTime flightDeparture = flight.getDepartureTime();
        LocalDateTime current = LocalDateTime.now();
        return !current.isAfter(flightDeparture.minusHours(24 * 3));

    }

    public BookingResult cancel() {
        if (status == BookingStatus.CANCELLED) {
            return new BookingResult(false, "Booking is already cancelled.");
        } else if (isCancellable()) {
            status = BookingStatus.CANCELLED;
            seat.release();
            return new BookingResult(true, "Booking cancelled successfully.");
        } else {
            return new BookingResult(false, "Booking cannot be cancelled. Cancellation period has passed.");
        }
    }

  /*public double calculateTotal() {
        return seat.calculatePrice() + flight.calculatePrice();
    }*/
    // غيرتها علشان يبقى ال discount بتاع  points شغال وده بيضبط عند malak 
    public double calculateTotal() {
    double total = seat.calculatePrice() + flight.calculatePrice();
    return total * (1 - passenger.getDiscountRate());
}
}
