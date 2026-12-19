
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SATELITE
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Passenger extends Person {

    private int frequentFlyerPoints;
    private List<Booking> bookings;

    public Passenger(String personId, String name, String passportNumber, LocalDate dateOfBirth,
            int frequentFlyerPoints) {
        super(personId, name, passportNumber, dateOfBirth);
        this.frequentFlyerPoints = frequentFlyerPoints;
        this.bookings = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Passenger";
    }

    @Override
    public double getDiscountRate() {
        if (frequentFlyerPoints >= 5000)
            return 0.10;
        if (frequentFlyerPoints >= 1000)
            return 0.05;
        return 0.0;
    }

    public void addBooking(Booking booking) {
        if (booking == null)
            throw new IllegalArgumentException("Booking cannot be null");
        if (!bookings.contains(booking))
            bookings.add(booking);
    }

    public void earnPoints(int points) {
        if (points < 0)
            throw new IllegalArgumentException("Points cannot be negative");
        frequentFlyerPoints += points;
    }

    /*
     * public int getFrequentFlyerPoints() {
     * if (points < 0)
     * throw new
     * IllegalArgumentException("Frequent Flyer Points cannot be negative");
     * return frequentFlyerPoints;
     * }
     */
    public int getFrequentFlyerPoints() {
        return frequentFlyerPoints;
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    @Override
    public String toString() {
        return super.toString() + ", points=" + frequentFlyerPoints
                + ", bookings=" + bookings.size();
    }

    // دي حاجة علشان تبان في main
    public String getTier() {
        if (frequentFlyerPoints >= 5000)
            return "Gold";
        if (frequentFlyerPoints >= 1000)
            return "Silver";
        return "Standard";
    }

}
