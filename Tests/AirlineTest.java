import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class AirlineTest {

    private Flight createFlight(String flightNumber) {
        return new TestFlight(flightNumber);
    }

    @Test
    void testAirlineConstructor() {
        Airline airline = new Airline("  SkyJet  ", "sj");

        assertEquals("SkyJet", airline.getName());
        assertEquals("SJ", airline.getCode());
        assertTrue(airline.getFlights().isEmpty());
    }

    @Test
    void testConstructorWithInvalidName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airline(null, "SJ"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("   ", "SJ"));
    }

    @Test
    void testConstructorWithInvalidCode() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airline("SkyJet", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("SkyJet", "   "));
    }

    @Test
    void testSetNameAndCode() {
        Airline airline = new Airline("SkyJet", "SJ");

        airline.setName("  Nile Wings  ");
        airline.setCode("nw");

        assertEquals("Nile Wings", airline.getName());
        assertEquals("NW", airline.getCode());
    }

    @Test
    void testAddFlightSuccessfully() {
        Airline airline = new Airline("SkyJet", "SJ");
        Flight flight = createFlight("SJ101");

        airline.addFlight(flight);

        assertEquals(1, airline.getFlights().size());
        assertTrue(airline.getFlights().contains(flight));
    }

    @Test
    void testAddNullFlight() {
        Airline airline = new Airline("SkyJet", "SJ");

        assertThrows(IllegalArgumentException.class,
                () -> airline.addFlight(null));
    }

    @Test
    void testPreventDuplicateFlightNumbers() {
        Airline airline = new Airline("SkyJet", "SJ");

        airline.addFlight(createFlight("SJ101"));

        assertThrows(IllegalArgumentException.class,
                () -> airline.addFlight(createFlight("sj101")));

        assertEquals(1, airline.getFlights().size());
    }

    @Test
    void testRemoveFlight() {
        Airline airline = new Airline("SkyJet", "SJ");
        Flight flight = createFlight("SJ101");

        airline.addFlight(flight);

        assertTrue(airline.removeFlight(flight));
        assertFalse(airline.removeFlight(flight));
        assertTrue(airline.getFlights().isEmpty());
    }

    @Test
    void testFlightsListIsUnmodifiable() {
        Airline airline = new Airline("SkyJet", "SJ");

        assertThrows(UnsupportedOperationException.class,
                () -> airline.getFlights().add(createFlight("SJ101")));
    }

    @Test
    void testToString() {
        Airline airline = new Airline("SkyJet", "SJ");
        airline.addFlight(createFlight("SJ101"));

        assertEquals("SkyJet (SJ) - 1 flight(s)", airline.toString());
    }

    private static class TestFlight extends Flight {

        TestFlight(String flightNumber) {
            super(
                    flightNumber,
                    "Cairo",
                    "London",
                    LocalDateTime.of(2026, 12, 20, 10, 0),
                    LocalDateTime.of(2026, 12, 20, 14, 0),
                    5000,
                    FlightStatus.SCHEDULED
            );
        }

        @Override
        public double calculatePrice() {
            return getBasePrice() + 500;
        }

        @Override
        public String getFlightType() {
            return "Test";
        }
    }
}
