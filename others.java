package AirplaneProgProject;

import java.time.LocalDateTime;

public class others {
    public static class Passenger {
        private final String passengerId;
        private final String name;
        private final String email;

        public Passenger(String passengerId, String name, String email) {
            this.passengerId = passengerId;
            this.name = name;
            this.email = email;
        }

        @Override
        public String toString() {
            return name + " (ID: " + passengerId + ", email: " + email + ")";
        }
    }

    public static class Flight {
        private final String flightNumber;
        private final String origin;
        private final String destination;
        private LocalDateTime departureTime;

        public Flight(String flightNumber, String origin, String destination, LocalDateTime departureTime) {
            this.flightNumber = flightNumber;
            this.origin = origin;
            this.destination = destination;
            this.departureTime = departureTime;
        }

        @Override
        public String toString() {
            return flightNumber + " (" + origin + " to " + destination + "), departing " + departureTime;
        }

        public LocalDateTime getDepartureTime() {
            return departureTime;
        }

        public double calculatePrice() {
            return 0;
        }
    }

    // public static class Seat {
    // private final String seatNumber;
    // private final String cabinClass;

    // public Seat(String seatNumber, String cabinClass) {
    // this.seatNumber = seatNumber;
    // this.cabinClass = cabinClass;
    // }

    // @Override
    // public String toString() {
    // return seatNumber + " (" + cabinClass + ")";
    // }
    // }
}
