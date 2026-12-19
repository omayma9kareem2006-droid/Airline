/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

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
    private Payment payment;

    public Booking(String bookingId, Passenger passenger, Flight flight, Seat seat) {

        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("Booking ID cannot be empty.");
        }

        this.bookingId = bookingId;
        this.passenger = Objects.requireNonNull(passenger, "Passenger cannot be null.");
        this.flight = Objects.requireNonNull(flight, "Flight cannot be null.");
        this.seat = Objects.requireNonNull(seat, "Seat cannot be null.");

        this.bookingDate = ZonedDateTime.now();
        this.status = BookingStatus.PENDING;
        this.payment = null;
    }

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

    public Payment getPayment() {
        return payment;
    }

    public String getBookingInfo() {
        return "Booking ID: " + bookingId
                + "\nPassenger: " + passenger.getName()
                + "\nFlight: " + flight.getFlightNumber()
                + "\nSeat: " + seat.getSeatNumber()
                + "\nStatus: " + status
                + "\nTotal: " + calculateTotal();
    }

    public BookingResult confirm() {

        if (status != BookingStatus.PENDING) {
            return new BookingResult(false,
                    "Booking cannot be confirmed. Current status: " + status);
        }

        if (payment == null
                || payment.getPaymentStatus() != PaymentStatus.SUCCESSFUL) {
            return new BookingResult(false,
                    "Payment is required before confirming the booking.");
        }

        try {
            seat.reserve();
            status = BookingStatus.CONFIRMED;

            return new BookingResult(true,
                    "Booking confirmed successfully.");

        } catch (SeatUnavailableException e) {
            return new BookingResult(false, e.getMessage());
        }
    }

    public boolean isCancellable() {

        if (status == BookingStatus.CANCELLED) {
            return false;
        }

        if (status == BookingStatus.PENDING) {
            return true;
        }

        LocalDateTime flightDeparture = flight.getDepartureTime();
        LocalDateTime current = LocalDateTime.now();

        return !current.isAfter(flightDeparture.minusHours(72));
    }

    @Override
    public BookingResult cancel() {

        if (status == BookingStatus.CANCELLED) {
            return new BookingResult(false,
                    "Booking is already cancelled.");
        }

        if (!isCancellable()) {
            return new BookingResult(false,
                    "Booking cannot be cancelled. Cancellation period has passed.");
        }

        if (payment != null
                && payment.getPaymentStatus() == PaymentStatus.SUCCESSFUL) {
            payment.refundPayment();
        }

        if (status == BookingStatus.CONFIRMED) {
            seat.release();
        }

        status = BookingStatus.CANCELLED;

        return new BookingResult(true,
                "Booking cancelled successfully.");
    }

    public double calculateTotal() {

        double total = seat.calculatePrice() + flight.calculatePrice();

        return total * (1 - passenger.getDiscountRate());
    }

    public void setPayment(Payment payment) {

        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException(
                    "Payment can only be assigned to a pending booking.");
        }

        if (this.payment != null) {
            throw new IllegalStateException(
                    "This booking already has a payment.");
        }

        this.payment = Objects.requireNonNull(payment,
                "Payment cannot be null.");
    }
}
