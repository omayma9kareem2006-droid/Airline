/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test_project;

/**
 *
 * @author fareha
 */
public abstract class seat implements Priceable{
    private String seatNumber;
    private boolean available;
    
     public seat(String seatNumber) {
        this.seatNumber =seatNumber;
        this.available = true;
    }
    
    public void reserve() {
    available = false;
    }
    
    public void release()
    {
      available=true;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public abstract double calculatePrice();
    
    public abstract String getSeatClass();
    
    
}
