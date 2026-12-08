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

/**
 *
 * @author fareha
 */
public class FirstClassSeat extends Seat {
    private boolean privateSuite;

    public FirstClassSeat(String seatNumber, boolean privateSuite) {
        super(seatNumber);
        this.privateSuite = privateSuite;
    }

    @Override
    public double calculatePrice() {
        double price = 5000;

        if (privateSuite) {
            price += 1500;
        }

        return price;
    }

    @Override
    public String getSeatClass() {
        return "FirstClassSeat";
    }

}
