package com.mycompany.airlinereservationsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.stage.Stage;

public class Appp extends Application {

    private static ReservationSystem system;

    @Override
    public void start(Stage primaryStage) {
        if (system == null) {
            system = createSampleSystem();
        }

        AirLineGUI gui = new AirLineGUI(system);
        gui.start(primaryStage);
    }

    public static ReservationSystem createSampleSystem() {

        ReservationSystem rs = new ReservationSystem();

        Airline skyJet = new Airline("SkyJet Airlines", "SJ");
        Airline nileAir = new Airline("Nile Wings", "NW");

        LocalDateTime dep1 = LocalDateTime.now().plusDays(1);
        LocalDateTime dep2 = LocalDateTime.now().plusDays(2);
        LocalDateTime dep3 = LocalDateTime.now().plusDays(3);
        LocalDateTime dep4 = LocalDateTime.now().plusDays(4);
        LocalDateTime dep5 = LocalDateTime.now().plusDays(5);

        Flight f1 = new DomesticFlight(
                "SJ101", "Cairo", "Alexandria",
                dep1, dep1.plusHours(1), 120.0,
                FlightStatus.SCHEDULED, 0.10
        );

        Flight f2 = new DomesticFlight(
                "SJ102", "Cairo", "Luxor",
                dep2, dep2.plusHours(2), 210.0,
                FlightStatus.SCHEDULED, 0.10
        );

        Flight f3 = new InternationalFlight(
                "NW205", "Cairo", "Dubai",
                dep3, dep3.plusHours(4), 480.0,
                FlightStatus.SCHEDULED, true, 75.0
        );

        Flight f4 = new DomesticFlight(
                "SJ103", "Cairo", "Aswan",
                dep4, dep4.plusHours(2), 260.0,
                FlightStatus.SCHEDULED, 0.12
        );

        Flight f5 = new InternationalFlight(
                "NW310", "Cairo", "London",
                dep5, dep5.plusHours(5), 790.0,
                FlightStatus.SCHEDULED, true, 120.0
        );

        String[] sampleSeatCodes = {
            "1A", "1B", "2A", "2B", "3A", "3B"
        };

        populateSeatsForFlight(f1, sampleSeatCodes);
        populateSeatsForFlight(f2, sampleSeatCodes);
        populateSeatsForFlight(f3, sampleSeatCodes);
        populateSeatsForFlight(f4, sampleSeatCodes);
        populateSeatsForFlight(f5, sampleSeatCodes);

        rs.addFlightToAirline(skyJet, f1);
        rs.addFlightToAirline(skyJet, f2);
        rs.addFlightToAirline(nileAir, f3);
        rs.addFlightToAirline(skyJet, f4);
        rs.addFlightToAirline(nileAir, f5);

        Passenger p1 = new Passenger(
                "P1001", "Kenzy Ahmed", "A1234567",
                LocalDate.of(2003, 5, 10), 1200
        );

        Passenger p2 = new Passenger(
                "P1002", "Mona Hassan", "B7654321",
                LocalDate.of(2002, 8, 22), 5200
        );

        Passenger p3 = new Passenger(
                "P1003", "Mariam Adel", "C4455667",
                LocalDate.of(2003, 11, 4), 250
        );

        rs.registerPassenger(p1);
        rs.registerPassenger(p2);
        rs.registerPassenger(p3);

        return rs;
    }

    public static void populateSeatsForFlight(
            Flight flight, String[] seatCodes) {

        if (flight == null || seatCodes == null) {
            return;
        }

        try {
            List<Seat> existingSeats = flight.getSeats();

            if (existingSeats != null && !existingSeats.isEmpty()) {
                return;
            }

            for (int i = 0; i < seatCodes.length; i++) {

                Seat seat;

                if (i < 2) {
                    // First Class
                    seat = new FirstClassSeat(
                            seatCodes[i],
                            i % 2 == 0
                    );
                } else if (i < 4) {
                    // Business Class
                    seat = new BusinessSeat(
                            seatCodes[i],
                            i % 2 == 0
                    );
                } else {
                    // Economy Class
                    seat = new EconomySeat(
                            seatCodes[i],
                            i % 2 == 0
                    );
                }

                addSeatToFlight(flight, seat);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private static void addSeatToFlight(Flight flight, Seat seat)
            throws Exception {

        // Try the flight's seat-adding method.
        String[] methodNames = {
            "addSeat", "registerSeat", "attachSeat"
        };

        for (String name : methodNames) {

            for (java.lang.reflect.Method method
                    : flight.getClass().getMethods()) {

                if (method.getName().equals(name)
                        && method.getParameterCount() == 1
                        && method.getParameterTypes()[0]
                                .isAssignableFrom(seat.getClass())) {

                    method.invoke(flight, seat);
                    return;
                }
            }
        }

        // Fallback if getSeats() returns a modifiable list.
        List<Seat> seats = flight.getSeats();

        if (seats != null) {
            seats.add(seat);
        } else {
            throw new IllegalStateException(
                    "Cannot access the flight seat list."
            );
        }
    }

    public static void main(String[] args) {
        system = createSampleSystem();
        launch(args);
    }
}
