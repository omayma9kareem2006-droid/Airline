package com.mycompany.airlinereservationsystem;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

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

        Flight f1 = new DomesticFlight("SJ101", "Cairo", "Alexandria", dep1, dep1.plusHours(1), 120.0, FlightStatus.SCHEDULED, 0.10);
        Flight f2 = new DomesticFlight("SJ102", "Cairo", "Luxor", dep2, dep2.plusHours(2), 210.0, FlightStatus.SCHEDULED, 0.10);
        Flight f3 = new InternationalFlight("NW205", "Cairo", "Dubai", dep3, dep3.plusHours(4), 480.0, FlightStatus.SCHEDULED, true, 75.0);
        Flight f4 = new DomesticFlight("SJ103", "Cairo", "Aswan", dep4, dep4.plusHours(2), 260.0, FlightStatus.SCHEDULED, 0.12);
        Flight f5 = new InternationalFlight("NW310", "Cairo", "London", dep5, dep5.plusHours(5), 790.0, FlightStatus.SCHEDULED, true, 120.0);

        String[] sampleSeatCodes = {"1A", "1B", "2A", "2B", "3A", "3B"};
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

        Passenger p1 = new Passenger("P1001", "Kenzy Ahmed", "A1234567", LocalDate.of(2003, 5, 10), 1200);
        Passenger p2 = new Passenger("P1002", "Mona Hassan", "B7654321", LocalDate.of(2002, 8, 22), 5200);
        Passenger p3 = new Passenger("P1003", "Mariam Adel", "C4455667", LocalDate.of(2003, 11, 4), 250);
        rs.registerPassenger(p1);
        rs.registerPassenger(p2);
        rs.registerPassenger(p3);

        return rs;
    }

    public static void populateSeatsForFlight(Flight flight, String[] seatCodes) {
        if (flight == null) {
            return;
        }
        try {
            List<Seat> existing = flight.getSeats();
            if (existing != null && !existing.isEmpty()) {
                return;
            }
        } catch (Exception ignored) {
        }

        try {
            Class<?> concreteSeatClass = findConcreteSeatSubclass();
            if (concreteSeatClass == null) {
                return;
            }

            Method addSeatMethod = findAddSeatMethod(flight.getClass(), concreteSeatClass);

            for (String code : seatCodes) {
                Object seatObj = instantiateConcreteSeat(concreteSeatClass, code, flight);
                if (seatObj == null) {
                    continue;
                }
                if (addSeatMethod != null) {
                    addSeatMethod.invoke(flight, seatObj);
                } else {
                    List<Seat> seats = flight.getSeats();
                    if (seats != null && seatObj instanceof Seat) {
                        seats.add((Seat) seatObj);
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    private static Class<?> findConcreteSeatSubclass() {
        String[] candidates = {
            "com.mycompany.airlinereservationsystem.BusinessSeat",
            "com.mycompany.airlinereservationsystem.EconomySeat",
            "com.mycompany.airlinereservationsystem.FirstClassSeat"
        };
        for (String clsName : candidates) {
            try {
                Class<?> c = Class.forName(clsName);
                if (Seat.class.isAssignableFrom(c) && !Modifier.isAbstract(c.getModifiers())) {
                    return c;
                }
            } catch (ClassNotFoundException ignored) {
            }
        }
        return null;
    }

    private static Method findAddSeatMethod(Class<?> flightClass, Class<?> seatClass) {
        String[] candidateNames = {"addSeat", "registerSeat", "attachSeat"};
        for (String name : candidateNames) {
            for (Method m : flightClass.getMethods()) {
                if (m.getName().equals(name) && m.getParameterCount() == 1
                        && m.getParameterTypes()[0].isAssignableFrom(Seat.class)) {
                    return m;
                }
            }
        }
        return null;
    }

    private static Object instantiateConcreteSeat(Class<?> seatClass, String code, Flight flight) {
        for (Constructor<?> c : seatClass.getConstructors()) {
            Class<?>[] params = c.getParameterTypes();
            try {
                if (params.length == 1 && params[0] == String.class) {
                    return c.newInstance(code);
                }
                if (params.length == 2 && params[0] == String.class && params[1] == double.class) {
                    return c.newInstance(code, 50.0);
                }
                if (params.length == 2 && params[0] == String.class && params[1] == boolean.class) {
                    return c.newInstance(code, true);
                }
                if (params.length == 2 && params[0] == String.class && params[1].isAssignableFrom(Flight.class)) {
                    return c.newInstance(code, flight);
                }
                if (params.length == 3 && params[0] == String.class && params[1] == double.class && params[2] == boolean.class) {
                    return c.newInstance(code, 50.0, true);
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    public static void main(String[] args) {
        system = createSampleSystem();
        launch(args);
    }
}