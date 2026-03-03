import java.util.ArrayList;
import java.util.List;

/**
 * Represents a passenger who can make reservations on flights.
 */
public class Passenger {
    // Attributes
    private String passengerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String passportNumber;
    
    // Relationships
    private List<Reservation> reservations;
    
    // Constructor
    public Passenger(String passengerId, String firstName, String lastName, 
                     String email, String phoneNumber, String passportNumber) {
        this.passengerId = passengerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.passportNumber = passportNumber;
        this.reservations = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getPassengerId() {
        return passengerId;
    }
    
    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getPassportNumber() {
        return passportNumber;
    }
    
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }
    
    public List<Reservation> getReservations() {
        return reservations;
    }
    
    // Operations
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public Reservation makeReservation(Flight flight, Seat seat) {
        if (flight != null && seat != null && seat.isAvailable()) {
            Reservation reservation = new Reservation(this, flight, seat);
            reservations.add(reservation);
            flight.addReservation(reservation);
            seat.reserve();
            return reservation;
        }
        return null;
    }
    
    public void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }
    
    public void cancelReservation(Reservation reservation) {
        if (reservations.contains(reservation)) {
            reservation.cancelReservation();
            reservations.remove(reservation);
        }
    }
    
    public List<Reservation> getActiveReservations() {
        List<Reservation> activeReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getStatus() == ReservationStatus.CONFIRMED ||
                reservation.getStatus() == ReservationStatus.CHECKED_IN) {
                activeReservations.add(reservation);
            }
        }
        return activeReservations;
    }
    
    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId='" + passengerId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
