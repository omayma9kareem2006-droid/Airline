/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SATELITE
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author fareha
 */
public abstract class Seat implements Priceable {
    // private String seatNumber;
    private final String seatNumber;
    private boolean available;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.available = true;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    /*
     * public void reserve() {
     * available = false;
     * }
     */

    public void reserve() throws SeatUnavailableException {
        if (!available) {
            throw new SeatUnavailableException("Seat " + seatNumber + " is already reserved.");
        }
        available = false;
    }

    public void release() {
        available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public abstract double calculatePrice();

    public abstract String getSeatClass();

}
