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
public class BusinessSeat extends Seat {

  private boolean loungeAccess;

  public BusinessSeat(String seatNumber, boolean loungeAccess) {
    super(seatNumber);
    this.loungeAccess = loungeAccess;
  }

  @Override
  public double calculatePrice() {
    double price = 3000;

    if (loungeAccess) {
      price += 500;
    }

    return price;
  }

  @Override
  public String getSeatClass() {
    return "BusinessSeat";
  }

}
