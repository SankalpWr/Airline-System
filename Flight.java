import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a flight operated by an airline between two airports.
 */
public class Flight {
    // Attributes
    private String flightNumber;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private FlightStatus status;
    
    // Relationships
    private Airline operatingAirline;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Airplane airplane;
    private Pilot firstPilot;
    private Pilot secondPilot;
    private List<Reservation> reservations;
    
    // Constructor
    public Flight(String flightNumber, LocalDateTime departureDateTime, 
                  LocalDateTime arrivalDateTime) {
        this.flightNumber = flightNumber;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.status = FlightStatus.SCHEDULED;
        this.reservations = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }
    
    public void setDepartureDateTime(LocalDateTime departureDateTime) {
        this.departureDateTime = departureDateTime;
    }
    
    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }
    
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }
    
    public FlightStatus getStatus() {
        return status;
    }
    
    public void setStatus(FlightStatus status) {
        this.status = status;
    }
    
    public Airline getOperatingAirline() {
        return operatingAirline;
    }
    
    public void setOperatingAirline(Airline operatingAirline) {
        this.operatingAirline = operatingAirline;
    }
    
    public Airport getDepartureAirport() {
        return departureAirport;
    }
    
    public void setDepartureAirport(Airport departureAirport) {
        this.departureAirport = departureAirport;
    }
    
    public Airport getArrivalAirport() {
        return arrivalAirport;
    }
    
    public void setArrivalAirport(Airport arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }
    
    public Airplane getAirplane() {
        return airplane;
    }
    
    public void setAirplane(Airplane airplane) {
        this.airplane = airplane;
    }
    
    public Pilot getFirstPilot() {
        return firstPilot;
    }
    
    public void setFirstPilot(Pilot firstPilot) {
        this.firstPilot = firstPilot;
    }
    
    public Pilot getSecondPilot() {
        return secondPilot;
    }
    
    public void setSecondPilot(Pilot secondPilot) {
        this.secondPilot = secondPilot;
    }
    
    public List<Reservation> getReservations() {
        return reservations;
    }
    
    // Operations
    public void assignAirplane(Airplane airplane) {
        this.airplane = airplane;
    }
    
    public void assignPilots(Pilot firstPilot, Pilot secondPilot) {
        if (firstPilot != null && secondPilot != null) {
            // Verify both pilots are employed by the operating airline
            if (firstPilot.getEmployer() == this.operatingAirline &&
                secondPilot.getEmployer() == this.operatingAirline) {
                this.firstPilot = firstPilot;
                this.secondPilot = secondPilot;
            } else {
                throw new IllegalArgumentException(
                    "Pilots must be employed by the operating airline");
            }
        }
    }
    
    public Reservation bookSeat(Passenger passenger, Seat seat) {
        // Check if seat is available and belongs to this flight's airplane
        if (airplane.getSeats().contains(seat) && seat.isAvailable()) {
            Reservation reservation = new Reservation(passenger, this, seat);
            reservations.add(reservation);
            return reservation;
        }
        return null;
    }
    
    public void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }
    
    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", departureDateTime=" + departureDateTime +
                ", arrivalDateTime=" + arrivalDateTime +
                ", status=" + status +
                ", departureAirport=" + (departureAirport != null ? 
                    departureAirport.getAirportCode() : "N/A") +
                ", arrivalAirport=" + (arrivalAirport != null ? 
                    arrivalAirport.getAirportCode() : "N/A") +
                '}';
    }
}
