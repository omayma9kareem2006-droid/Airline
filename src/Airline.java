
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Airline {
    private String name;
    private String code;
    private final List<Flight> flights = new ArrayList<>();

    public Airline(String name, String code) {
        setName(name);
        setCode(code);
    }

    public void addFlight(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null.");
        }

        for (Flight existing : flights) {
            if (existing.getFlightNumber().equalsIgnoreCase(flight.getFlightNumber())) {
                throw new IllegalArgumentException(
                        "Flight " + flight.getFlightNumber() + " already exists in this airline.");
            }
        }

        flights.add(flight);
    }

    public boolean removeFlight(Flight flight) {
        return flights.remove(flight);
    }

    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Airline name is required.");
        }
        this.name = name.trim();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Airline code is required.");
        }
        this.code = code.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return name + " (" + code + ") - " + flights.size() + " flight(s)";
    }
}
