import com.mycompany.airlinereservationsystem.Flight;
import com.mycompany.airlinereservationsystem.FlightStatus;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.time.LocalDateTime;

class FlightTest {

    private TestFlight createFlight(String flightNumber) {
        return new TestFlight(flightNumber);
    }

    @Test
    void testFlightConstructor() {
        Flight flight = createFlight("SJ101");

        assertEquals("SJ101", flight.getFlightNumber());
        assertEquals("Cairo", flight.getOrigin());
        assertEquals("London", flight.getDestination());
        assertEquals(5000, flight.getBasePrice());
        assertEquals(FlightStatus.SCHEDULED, flight.getStatus());
    }

    @Test
    void testConstructorWithNullFlightNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(null));
    }

    @Test
    void testConstructorWithNullOrigin() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(
                        "SJ101", null, "London",
                        LocalDateTime.of(2026, 12, 20, 10, 0),
                        LocalDateTime.of(2026, 12, 20, 14, 0),
                        5000, FlightStatus.SCHEDULED
                ));
    }

    @Test
    void testConstructorWithNullDestination() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(
                        "SJ101", "Cairo", null,
                        LocalDateTime.of(2026, 12, 20, 10, 0),
                        LocalDateTime.of(2026, 12, 20, 14, 0),
                        5000, FlightStatus.SCHEDULED
                ));
    }

    @Test
    void testConstructorWithNullDepartureTime() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(
                        "SJ101", "Cairo", "London",
                        null,
                        LocalDateTime.of(2026, 12, 20, 14, 0),
                        5000, FlightStatus.SCHEDULED
                ));
    }

    @Test
    void testConstructorWithNullArrivalTime() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(
                        "SJ101", "Cairo", "London",
                        LocalDateTime.of(2026, 12, 20, 10, 0),
                        null,
                        5000, FlightStatus.SCHEDULED
                ));
    }

    @Test
    void testConstructorWithNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new TestFlight(
                        "SJ101", "Cairo", "London",
                        LocalDateTime.of(2026, 12, 20, 10, 0),
                        LocalDateTime.of(2026, 12, 20, 14, 0),
                        -100, FlightStatus.SCHEDULED
                ));
    }

    @Test
    void testNullStatusDefaultsToScheduled() {
        TestFlight flight = new TestFlight(
                "SJ101", "Cairo", "London",
                LocalDateTime.of(2026, 12, 20, 10, 0),
                LocalDateTime.of(2026, 12, 20, 14, 0),
                5000, null
        );

        assertEquals(FlightStatus.SCHEDULED, flight.getStatus());
    }

    @Test
    void testGetDuration() {
        Flight flight = createFlight("SJ101");

        assertEquals(Duration.ofHours(4), flight.getDuration());
    }

    @Test
    void testCompareTo() {
        Flight first = createFlight("SJ101");
        Flight second = createFlight("SJ202");

        assertTrue(first.compareTo(second) < 0);
        assertTrue(second.compareTo(first) > 0);
        assertEquals(0, first.compareTo(createFlight("SJ101")));
    }

    @Test
    void testCompareToNull() {
        Flight flight = createFlight("SJ101");

        assertThrows(IllegalArgumentException.class,
                () -> flight.compareTo(null));
    }

    @Test
    void testCalculatePrice() {
        Flight flight = createFlight("SJ101");

        assertEquals(5500, flight.getPrice());
    }

    @Test
    void testSetBasePrice() {
        TestFlight flight = createFlight("SJ101");

        flight.setBasePrice(7000);

        assertEquals(7000, flight.getBasePrice());
        assertEquals(7500, flight.getPrice());
    }

    @Test
    void testSetNegativeBasePrice() {
        TestFlight flight = createFlight("SJ101");

        assertThrows(IllegalArgumentException.class,
                () -> flight.setBasePrice(-500));
    }

    @Test
    void testSetFlightNumber() {
        TestFlight flight = createFlight("SJ101");

        flight.setFlightNumber("SJ202");

        assertEquals("SJ202", flight.getFlightNumber());
    }

    @Test
    void testSetNullFlightNumber() {
        TestFlight flight = createFlight("SJ101");

        assertThrows(IllegalArgumentException.class,
                () -> flight.setFlightNumber(null));
    }

    @Test
    void testSetNullStatus() {
        TestFlight flight = createFlight("SJ101");

        flight.setStatus(null);

        assertEquals(FlightStatus.SCHEDULED, flight.getStatus());
    }

    private static class TestFlight extends Flight {

        TestFlight(String flightNumber) {
            this(
                    flightNumber,
                    "Cairo",
                    "London",
                    LocalDateTime.of(2026, 12, 20, 10, 0),
                    LocalDateTime.of(2026, 12, 20, 14, 0),
                    5000,
                    FlightStatus.SCHEDULED
            );
        }

        TestFlight(String flightNumber, String origin, String destination,
                   LocalDateTime departureTime, LocalDateTime arrivalTime,
                   double basePrice, FlightStatus status) {
            super(flightNumber, origin, destination, departureTime,
                    arrivalTime, basePrice, status);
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

