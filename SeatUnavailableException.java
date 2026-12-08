/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;

/**
 *
 * @author SATELITE
 */


public class SeatUnavailableException extends Exception {

    public SeatUnavailableException(String message) {
        super(message);
    }
}
// NEW CLASS خدوا بالكم 
// عملتة علشان ميحجش نفس الكرسي اكتر من مرة مادام اتحجز قبل كدة 
// بيقدر يتحجز تاني لو CANCELو دة في BOOKING 