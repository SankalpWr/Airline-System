import java.util.ArrayList;
import java.util.List;

/**
 * Represents an airport identified by its airport code and located in a city.
 */
public class Airport {
    // Attributes
    private String airportCode;
    private String name;
    private String timezone;
    
    // Relationships
    private City city;
    private List<Flight> departingFlights;
    private List<Flight> arrivingFlights;
    
    // Constructor
    public Airport(String airportCode, String name, String timezone) {
        this.airportCode = airportCode;
        this.name = name;
        this.timezone = timezone;
        this.departingFlights = new ArrayList<>();
        this.arrivingFlights = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getAirportCode() {
        return airportCode;
    }
    
    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getTimezone() {
        return timezone;
    }
    
    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }
    
    public City getCity() {
        return city;
    }
    
    public void setCity(City city) {
        this.city = city;
    }
    
    public List<Flight> getDepartingFlights() {
        return departingFlights;
    }
    
    public List<Flight> getArrivingFlights() {
        return arrivingFlights;
    }
    
    // Operations
    public void addFlight(Flight flight) {
        if (flight != null) {
            if (flight.getDepartureAirport() == this) {
                if (!departingFlights.contains(flight)) {
                    departingFlights.add(flight);
                }
            }
            if (flight.getArrivalAirport() == this) {
                if (!arrivingFlights.contains(flight)) {
                    arrivingFlights.add(flight);
                }
            }
        }
    }
    
    public void removeFlight(Flight flight) {
        departingFlights.remove(flight);
        arrivingFlights.remove(flight);
    }
    
    public List<Flight> getAllFlights() {
        List<Flight> allFlights = new ArrayList<>();
        allFlights.addAll(departingFlights);
        allFlights.addAll(arrivingFlights);
        return allFlights;
    }
    
    @Override
    public String toString() {
        return "Airport{" +
                "airportCode='" + airportCode + '\'' +
                ", name='" + name + '\'' +
                ", timezone='" + timezone + '\'' +
                ", city=" + (city != null ? city.getCityName() : "N/A") +
                '}';
    }
}
