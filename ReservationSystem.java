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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Central class of the system: manages airlines, flights, passengers and bookings.
 *
 * Assumed APIs from teammates' classes:
 *  - Airline:   getFlights(): List<Flight>
 *  - Flight:    implements Comparable<Flight>; getOrigin(), getDestination(),
 *               getFlightNumber(), calculatePrice()
 *  - Seat:      isAvailable(), getSeatNumber()
 *  - Passenger: getPersonId(), addBooking(Booking)
 *  - Booking:   constructor Booking(String id, LocalDate date, Passenger p, Flight f, Seat s),
 *               getBookingId(), confirm(): BookingResult, cancel(): BookingResult
 *  - SeatUnavailableException extends Exception
 */
public class ReservationSystem {

    private final List<Airline> airlines = new ArrayList<>();
    private final List<Flight> flights = new ArrayList<>();
    private final List<Passenger> passengers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int bookingCounter = 0;

    // ---------- Registration ----------

  /*  public void addAirline(Airline airline) {
        if (airline == null) {
            throw new IllegalArgumentException("Airline cannot be null.");
        }
        airlines.add(airline);
        for (Flight f : airline.getFlights()) {
            addFlight(f);
        }
    }*/
    // لمنع تكرار نفس الشركة
    public void addAirline(Airline airline) {
        if (airline == null) {
            throw new IllegalArgumentException("Airline cannot be null.");
        }
        if (!airlines.contains(airline)) {
            airlines.add(airline);
        }
        for (Flight f : airline.getFlights()) {
            addFlight(f);
        }
    }

    public void addFlight(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null.");
        }
        if (!flights.contains(flight)) {
            flights.add(flight);
        }
    }

    public void registerPassenger(Passenger passenger) {
        if (passenger == null) {
            throw new IllegalArgumentException("Passenger cannot be null.");
        }
        if (!passengers.contains(passenger)) {
            passengers.add(passenger);
        }
    }

    // ---------- Booking operations ----------

   /* public Booking createBooking(Passenger passenger, Flight flight, Seat seat)
            throws SeatUnavailableException {
        if (passenger == null || flight == null || seat == null) {
            throw new IllegalArgumentException("Passenger, flight and seat are required.");
        }
        if (!passengers.contains(passenger)) {
            throw new IllegalArgumentException("Passenger is not registered.");
        }
        if (!seat.isAvailable()) {
            throw new SeatUnavailableException(
                    "Seat " + seat.getSeatNumber() + " is not available.");
        }

        Booking booking = new Booking(generateBookingId(), LocalDate.now(),
                passenger, flight, seat);
        bookings.add(booking);
        passenger.addBooking(booking);
        return booking;
    }*/
    public Booking createBooking(Passenger passenger, Flight flight, Seat seat)
        throws SeatUnavailableException {
    if (passenger == null || flight == null || seat == null) {
        throw new IllegalArgumentException("Passenger, flight and seat are required.");
    }
    if (!passengers.contains(passenger)) {
        throw new IllegalArgumentException("Passenger is not registered.");
    }

    Booking booking = new Booking(generateBookingId(), passenger, flight, seat);
    BookingResult result = booking.confirm();
    if (!result.isSuccess()) {
        throw new SeatUnavailableException(result.getMessage());
    }

    //bookings.add(booking);
    //passenger.addBooking(booking);
    bookings.add(booking);
passenger.addBooking(booking);
passenger.earnPoints((int) (booking.calculateTotal() / 10));   
// ياخد إجمالي سعر الحجز، يقسمه على 10، والناتج هو النقط اللي تتضاف.
 return booking;
}
    public BookingResult confirmBooking(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            return new BookingResult(false, "Booking not found.");
        }
        return booking.confirm();
    }

    public BookingResult cancelBooking(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            return new BookingResult(false, "Booking not found.");
        }
        return booking.cancel();
    }

    // ---------- Searching and sorting ----------

    public List<Flight> searchFlights(String from, String to) {
        List<Flight> result = new ArrayList<>();
        if (from == null || to == null) {
            return result;
        }
        for (Flight f : flights) {
            if (f.getOrigin().equalsIgnoreCase(from.trim())
                    && f.getDestination().equalsIgnoreCase(to.trim())) {
                result.add(f);
            }
        }
        return result;
    }

    // Sorted using Flight.compareTo() through the generic sort
    public List<Flight> sortedFlights() {
        List<Flight> copy = new ArrayList<>(flights);
        GenericSorter.sort(copy);
        return copy;
    }

    // Sorted by any other criteria (e.g. price) without changing the sort code
    public List<Flight> sortedFlights(Comparator<? super Flight> comparator) {
        List<Flight> copy = new ArrayList<>(flights);
        GenericSorter.sort(copy, comparator);
        return copy;
    }

    public Flight latestFlight() {
        return GenericSorter.max(flights);
    }

    // ---------- Helpers ----------

    private Booking findBooking(String bookingId) {
        if (bookingId == null) {
            return null;
        }
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId.trim())) {
                return b;
            }
        }
        return null;
    }

    private String generateBookingId() {
        return String.format("BK%04d", ++bookingCounter);
    }

    // ---------- Getters (return copies for encapsulation) ----------

    public List<Airline> getAirlines() {
        return new ArrayList<>(airlines);
    }

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(passengers);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }
    /////new//////
    public Passenger findPassengerById(String id) {
        if (id == null) {
            return null;
        }
        String target = id.trim();
        for (Passenger p : passengers) {
            if (p.getPersonId() != null && p.getPersonId().equalsIgnoreCase(target)) {
                return p;
            }
        }
        return null;
    }

    public Airline findAirlineByCode(String code) {
        if (code == null) {
            return null;
        }
        String target = code.trim();
        for (Airline a : airlines) {
            if (a.getCode() != null && a.getCode().equalsIgnoreCase(target)) {
                return a;
            }
        }
        return null;
    }

    public void addFlightToAirline(Airline airline, Flight flight) {
        if (airline == null) {
            throw new IllegalArgumentException("Airline cannot be null.");
        }
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null.");
        }
        if (!airlines.contains(airline)) {
            airlines.add(airline);
        }
        if (!airline.getFlights().contains(flight)) {
            airline.addFlight(flight);
        }
        addFlight(flight);
    }
    
}
