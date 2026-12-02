
package com.mycompany.airlinereservationsystemproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ReservationSystem {

    private List<Flight> flights;
    private List<Booking> bookings;

    public ReservationSystem() {
        flights = new ArrayList<>();
        bookings = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null");
        }

        flights.add(flight);
    }

    public boolean removeFlight(String flightNumber) {

        for (Booking booking : bookings) {
            if (booking.getFlight().getFlightNumber().equalsIgnoreCase(flightNumber)
                    && booking.getStatus() != BookingStatus.CANCELLED) {
                return false;
            }
        }

        Iterator<Flight> iterator = flights.iterator();

        while (iterator.hasNext()) {
            Flight flight = iterator.next();

            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                iterator.remove();
                return true;
            }
        }

        return false;
    }

    public Flight findFlight(String flightNumber) {

        for (Flight flight : flights) {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return flight;
            }
        }

        return null;
    }

    public void displayFlights() {

        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }

        for (Flight flight : flights) {
            System.out.println(flight);
        }
    }

    public void sortByPriceAscending() {
        GenericSorter.sort(
                flights,
                Comparator.comparingDouble(Flight::getPrice)
        );
    }

    public void sortByPriceDescending() {
        GenericSorter.sort(
                flights,
                Comparator.comparingDouble(Flight::getPrice).reversed()
        );
    }

    public void sortByDepartureTime() {
        GenericSorter.sort(
                flights,
                Comparator.comparing(Flight::getDepartureTime)
        );
    }

    public void sortByDuration() {
        GenericSorter.sort(
                flights,
                Comparator.comparing(Flight::getDuration)
        );
    }

    public void sortByFlightNumber() {
        Collections.sort(flights);
    }

    public void displayAvailableSeats(String flightNumber) {

        Flight flight = findFlight(flightNumber);

        if (flight == null) {
            System.out.println("Flight not found.");
            return;
        }

        List<Seat> availableSeats = flight.findAvailableSeats();

        if (availableSeats.isEmpty()) {
            System.out.println("No available seats.");
            return;
        }

        for (Seat seat : availableSeats) {
            System.out.println(
                    seat.getSeatNumber() + " | "
                    + seat.getSeatClass() + " | "
                    + seat.calculatePrice()
            );
        }
    }

    public void addBooking(Booking booking) {

        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        Flight flight = booking.getFlight();
        Seat seat = booking.getSeat();

        if (!flights.contains(flight)) {
            throw new IllegalArgumentException(
                    "Flight does not exist in the system."
            );
        }

        if (!flight.getSeats().contains(seat)) {
            throw new IllegalArgumentException(
                    "Seat does not belong to this flight."
            );
        }

        if (!seat.isAvailable()) {
            throw new IllegalStateException("Seat is not available.");
        }

        for (Booking existingBooking : bookings) {
            if (existingBooking.getBookingId().equalsIgnoreCase(
                    booking.getBookingId())) {
                throw new IllegalArgumentException(
                        "Booking ID already exists."
                );
            }
        }

        seat.reserve();
        bookings.add(booking);
    }

    public void displayBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking.getBookingInfo());
            System.out.println("--------------------");
        }
    }

    public BookingResult confirmBooking(String bookingId) {

        for (Booking booking : bookings) {
            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                return booking.confirm();
            }
        }

        return new BookingResult(false, "Booking not found.");
    }

    public BookingResult cancelBooking(String bookingId) {

        for (Booking booking : bookings) {
            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                return booking.cancel();
            }
        }

        return new BookingResult(false, "Booking not found.");
    }

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }
}
