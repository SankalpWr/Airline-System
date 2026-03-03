import java.util.ArrayList;
import java.util.List;

/**
 * Represents a city where airports are located.
 */
public class City {
    // Attributes
    private String cityName;
    private String country;
    private String stateProvince;
    
    // Relationships
    private List<Airport> airports;
    
    // Constructor
    public City(String cityName, String country, String stateProvince) {
        this.cityName = cityName;
        this.country = country;
        this.stateProvince = stateProvince;
        this.airports = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getCityName() {
        return cityName;
    }
    
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getStateProvince() {
        return stateProvince;
    }
    
    public void setStateProvince(String stateProvince) {
        this.stateProvince = stateProvince;
    }
    
    public List<Airport> getAirports() {
        return airports;
    }
    
    // Operations
    public void addAirport(Airport airport) {
        if (airport != null && !airports.contains(airport)) {
            airports.add(airport);
            airport.setCity(this);
        }
    }
    
    public void removeAirport(Airport airport) {
        airports.remove(airport);
    }
    
    @Override
    public String toString() {
        return "City{" +
                "cityName='" + cityName + '\'' +
                ", country='" + country + '\'' +
                ", stateProvince='" + stateProvince + '\'' +
                '}';
    }
}
