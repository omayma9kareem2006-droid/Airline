/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SATELITE
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ReservationSystem {

    private final List<Airline> airlines = new ArrayList<>();
    private final List<Flight> flights = new ArrayList<>();
    private final List<Passenger> passengers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    private int bookingCounter = 0;

    private int paymentCounter = 0;

    // ---------- Registration ----------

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

    // ---------- Booking Operations ----------

    public Booking createBooking(
            Passenger passenger,
            Flight flight,
            Seat seat) throws SeatUnavailableException {

        if (passenger == null || flight == null || seat == null) {
            throw new IllegalArgumentException(
                    "Passenger, flight and seat are required.");
        }

        if (!passengers.contains(passenger)) {
            throw new IllegalArgumentException(
                    "Passenger is not registered.");
        }

        if (!flights.contains(flight)) {
            throw new IllegalArgumentException(
                    "Flight does not belong to this system.");
        }

        if (!flight.getSeats().contains(seat)) {
            throw new IllegalArgumentException(
                    "Seat does not belong to this flight.");
        }

        if (!seat.isAvailable()) {
            throw new SeatUnavailableException(
                    "Seat " + seat.getSeatNumber() + " is not available.");
        }

        // Create a pending booking without reserving the seat.
        Booking booking = new Booking(
                generateBookingId(), passenger, flight, seat);

        bookings.add(booking);
        passenger.addBooking(booking);

        return booking;
    }

    // ---------- Payment Operations ----------

    public BookingResult payForBooking(
            String bookingId,
            PaymentMethod method) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            return new BookingResult(false, "Booking not found.");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            return new BookingResult(
                    false, "Booking is not pending payment.");
        }

        if (method == null) {
            return new BookingResult(
                    false, "Please select a payment method.");
        }

        if (!booking.getSeat().isAvailable()) {
            return new BookingResult(
                    false, "Selected seat is no longer available.");
        }

        Payment payment;

        try {

            payment = new Payment(
                    generatePaymentId(),
                    booking.calculateTotal(),
                    method);

            payment.processPayment();

            booking.setPayment(payment);

            // Confirm booking and reserve the seat.
            BookingResult result = booking.confirm();

            if (!result.isSuccess()) {
                payment.refundPayment();
                return result;
            }

            // Award points only after successful payment.
            booking.getPassenger().earnPoints(
                    (int) (booking.calculateTotal() / 10));

            return new BookingResult(
                    true,
                    "Payment successful. Booking confirmed!");

        } catch (Exception ex) {

            return new BookingResult(
                    false,
                    "Payment failed: " + ex.getMessage());
        }
    }

    // ---------- Confirmation ----------

    public BookingResult confirmBooking(String bookingId) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            return new BookingResult(false, "Booking not found.");
        }

        if (booking.getPayment() == null
                || booking.getPayment().getPaymentStatus() != PaymentStatus.SUCCESSFUL) {

            return new BookingResult(
                    false,
                    "Payment is required before confirmation.");
        }

        if (booking.getStatus() == BookingStatus.CONFIRMED) {
            return new BookingResult(
                    false,
                    "Booking is already confirmed.");
        }

        return booking.confirm();
    }

    // ---------- Cancellation ----------

    public BookingResult cancelBooking(String bookingId) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            return new BookingResult(false, "Booking not found.");
        }

        return booking.cancel();
    }

    // ---------- Searching ----------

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

    // ---------- Sorting ----------

    public List<Flight> sortedFlights() {

        List<Flight> copy = new ArrayList<>(flights);

        GenericSorter.sort(copy);

        return copy;
    }

    public List<Flight> sortedFlights(
            Comparator<? super Flight> comparator) {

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

    private String generatePaymentId() {
        return String.format("PAY%04d", ++paymentCounter);
    }

    // ---------- Getters ----------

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

    // ---------- Find Passenger ----------

    public Passenger findPassengerById(String id) {

        if (id == null) {
            return null;
        }

        String target = id.trim();

        for (Passenger p : passengers) {

            if (p.getPersonId() != null
                    && p.getPersonId().equalsIgnoreCase(target)) {

                return p;
            }
        }

        return null;
    }

    // ---------- Find Airline ----------

    public Airline findAirlineByCode(String code) {

        if (code == null) {
            return null;
        }

        String target = code.trim();

        for (Airline a : airlines) {

            if (a.getCode() != null
                    && a.getCode().equalsIgnoreCase(target)) {

                return a;
            }
        }

        return null;
    }

    // ---------- Add Flight to Airline ----------

    public void addFlightToAirline(
            Airline airline, Flight flight) {

        if (airline == null) {
            throw new IllegalArgumentException(
                    "Airline cannot be null.");
        }

        if (flight == null) {
            throw new IllegalArgumentException(
                    "Flight cannot be null.");
        }

        if (!airlines.contains(airline)) {
            airlines.add(airline);
        }

        if (!airline.getFlights().contains(flight)) {
            airline.addFlight(flight);
        }

        addFlight(flight);
    }

    // ---------- Find Flight ----------

    public Flight findFlightByNumber(String flightNumber) {
        if (flightNumber == null) {
            return null;
        }

        for (Flight flight : flights) {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber.trim())) {
                return flight;
            }
        }

        return null;
    }

    // ---------- Remove Flight ----------

    public void removeFlight(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null.");
        }

        if (!flights.contains(flight)) {
            throw new IllegalArgumentException("Flight not found.");
        }

        for (Booking booking : bookings) {
            if (booking.getFlight() == flight) {
                throw new IllegalStateException(
                        "Cannot delete a flight that has booking history.");
            }
        }

        flights.remove(flight);

        for (Airline airline : airlines) {
            airline.removeFlight(flight);
        }
    }

    // ---------- Remove Airline ----------

    public void removeAirline(Airline airline) {
        if (airline == null) {
            throw new IllegalArgumentException("Airline cannot be null.");
        }

        if (!airlines.contains(airline)) {
            throw new IllegalArgumentException("Airline not found.");
        }

        if (!airline.getFlights().isEmpty()) {
            throw new IllegalStateException(
                    "Cannot delete an airline that still has flights.");
        }

        airlines.remove(airline);
    }

    // ---------- Get Payments ----------

    public List<Payment> getPayments() {
        List<Payment> payments = new ArrayList<>();

        for (Booking booking : bookings) {
            if (booking.getPayment() != null) {
                payments.add(booking.getPayment());
            }
        }

        return payments;
    }
}
