import java.util.ArrayList;
import java.util.List;

/**
 * Represents an airplane (equipment) used for flights with a configuration of seats.
 */
public class Airplane {
    // Attributes
    private String registrationNumber;
    private String model;
    private String manufacturer;
    private int totalSeats;
    
    // Relationships
    private List<Seat> seats;
    
    // Constructor
    public Airplane(String registrationNumber, String model, String manufacturer) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.manufacturer = manufacturer;
        this.seats = new ArrayList<>();
        this.totalSeats = 0;
    }
    
    // Getters and Setters
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public int getTotalSeats() {
        return totalSeats;
    }
    
    public List<Seat> getSeats() {
        return seats;
    }
    
    // Operations
    public void addSeat(Seat seat) {
        if (seat != null && !seats.contains(seat)) {
            seats.add(seat);
            seat.setAirplane(this);
            totalSeats = seats.size();
        }
    }
    
    public void removeSeat(Seat seat) {
        if (seats.remove(seat)) {
            totalSeats = seats.size();
        }
    }
    
    public Seat getSeat(int rowNumber, char position) {
        for (Seat seat : seats) {
            if (seat.getRowNumber() == rowNumber && 
                seat.getPosition() == position) {
                return seat;
            }
        }
        return null;
    }
    
    public List<Seat> getAllSeats() {
        return new ArrayList<>(seats);
    }
    
    public List<Seat> getAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.isAvailable()) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }
    
    @Override
    public String toString() {
        return "Airplane{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", model='" + model + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", totalSeats=" + totalSeats +
                '}';
    }
}
