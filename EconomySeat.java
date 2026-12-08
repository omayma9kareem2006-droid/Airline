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
public class EconomySeat extends Seat {

    private boolean extraLegroom;

    public EconomySeat(String seatNumber, boolean extraLegroom) {
        super(seatNumber);
        this.extraLegroom = extraLegroom;

    }

    @Override
    public double calculatePrice() {
        if (extraLegroom) {
            return 1500;
        }
        return 1000;
    }

    @Override
    public String getSeatClass() {
        return "EconomySeat";
    }

}
