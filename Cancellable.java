package com.mycompany.airlinereservationsystem;
public interface Cancellable {

    public BookingResult cancel();

    public boolean isCancellable();

}
