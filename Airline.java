 *
 * @author SATELITE
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Airline{
    private String name;
    private String code;
    private List<Flight> flights;

 public Airline(String name, String code){
 if (name == null || name.isBlank())
            throw new IllegalArgumentException("Airline name is required");
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Airline code is required");
        this.name = name;
        this.code = code.toUpperCase();
        this.flights = new ArrayList<>();
    
 }
public void addFlight(Flight flight) {
        if (flight == null)
            throw new IllegalArgumentException("Flight cannot be null");
        for (Flight f : flights) {
            if (f.getFlightNumber().equals(flight.getFlightNumber()))
                throw new IllegalArgumentException(
                        "Flight " + flight.getFlightNumber() + " already exists");
        }
        flights.add(flight);
    }

    /** Read-only view of this airline's flights. */
    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    public String getName() { return name; }
    public String getCode() { return code; }

    @Override
    public String toString() {
        return name + " (" + code + ") - " + flights.size() + " flight(s)";
    }
}
