package AirplaneProgProject;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Objects;

import AirplaneProgProject.others.Flight;
import AirplaneProgProject.others.Passenger;
import airlineProject.Seat;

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

    public BookingResult confirm() {
        if (status == BookingStatus.PENDING) {
            status = BookingStatus.CONFIRMED;
            return new BookingResult(true, "Booking confirmed successfully.");
        } else if (status == BookingStatus.CONFIRMED) {
            return new BookingResult(false, "Booking is already confirmed.");
        } else {
            return new BookingResult(false, "Booking cannot be confirmed. Current status: " + status);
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

    public double calculateTotal() {
        return seat.calculatePrice() + flight.calculatePrice();
    }
}
