import java.util.ArrayList;
import java.util.List;

/**
 * Represents an airline company that operates flights and employs pilots.
 */
public class Airline {
    // Attributes
    private String airlineCode;
    private String name;
    private String country;
    private List<Flight> flights;
    private List<Pilot> pilots;
    
    // Constructor
    public Airline(String airlineCode, String name, String country) {
        this.airlineCode = airlineCode;
        this.name = name;
        this.country = country;
        this.flights = new ArrayList<>();
        this.pilots = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getAirlineCode() {
        return airlineCode;
    }
    
    public void setAirlineCode(String airlineCode) {
        this.airlineCode = airlineCode;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public List<Flight> getFlights() {
        return flights;
    }
    
    public List<Pilot> getPilots() {
        return pilots;
    }
    
    // Operations
    public void addFlight(Flight flight) {
        if (flight != null && !flights.contains(flight)) {
            flights.add(flight);
            flight.setOperatingAirline(this);
        }
    }
    
    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }
    
    public void employPilot(Pilot pilot) {
        if (pilot != null && !pilots.contains(pilot)) {
            pilots.add(pilot);
            pilot.setEmployer(this);
        }
    }
    
    public void terminatePilot(Pilot pilot) {
        pilots.remove(pilot);
    }
    
    @Override
    public String toString() {
        return "Airline{" +
                "airlineCode='" + airlineCode + '\'' +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
