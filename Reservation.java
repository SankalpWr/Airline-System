import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a reservation that connects a passenger, a seat, and a flight.
 * This class models the ternary relationship: a passenger occupies a seat on a flight.
 */
public class Reservation {
    // Attributes
    private String reservationNumber;
    private LocalDateTime bookingDate;
    private ReservationStatus status;
    private double price;
    
    // Relationships - representing the ternary relationship
    private Passenger passenger;
    private Flight flight;
    private Seat seat;
    
    // Constructor
    public Reservation(Passenger passenger, Flight flight, Seat seat) {
        this.reservationNumber = generateReservationNumber();
        this.bookingDate = LocalDateTime.now();
        this.status = ReservationStatus.PENDING;
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.price = 0.0;
    }
    
    // Constructor with price
    public Reservation(Passenger passenger, Flight flight, Seat seat, double price) {
        this(passenger, flight, seat);
        this.price = price;
    }
    
    // Getters and Setters
    public String getReservationNumber() {
        return reservationNumber;
    }
    
    public void setReservationNumber(String reservationNumber) {
        this.reservationNumber = reservationNumber;
    }
    
    public LocalDateTime getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }
    
    public ReservationStatus getStatus() {
        return status;
    }
    
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public Passenger getPassenger() {
        return passenger;
    }
    
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
    
    public Flight getFlight() {
        return flight;
    }
    
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
    
    public Seat getSeat() {
        return seat;
    }
    
    public void setSeat(Seat seat) {
        this.seat = seat;
    }
    
    // Operations
    private String generateReservationNumber() {
        // Generate a unique reservation number
        return "RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public void confirmReservation() {
        if (status == ReservationStatus.PENDING) {
            status = ReservationStatus.CONFIRMED;
            seat.reserve();
        }
    }
    
    public void cancelReservation() {
        if (status == ReservationStatus.CONFIRMED || 
            status == ReservationStatus.PENDING) {
            status = ReservationStatus.CANCELLED;
            seat.release();
        }
    }
    
    public void checkIn() {
        if (status == ReservationStatus.CONFIRMED) {
            status = ReservationStatus.CHECKED_IN;
        }
    }
    
    public boolean isActive() {
        return status == ReservationStatus.CONFIRMED || 
               status == ReservationStatus.CHECKED_IN;
    }
    
    public String getReservationDetails() {
        return String.format(
            "Reservation: %s\nPassenger: %s\nFlight: %s\nSeat: %s\nStatus: %s\nPrice: $%.2f",
            reservationNumber,
            passenger.getFullName(),
            flight.getFlightNumber(),
            seat.getSeatIdentifier(),
            status,
            price
        );
    }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationNumber='" + reservationNumber + '\'' +
                ", bookingDate=" + bookingDate +
                ", status=" + status +
                ", price=" + price +
                ", passenger=" + (passenger != null ? passenger.getFullName() : "N/A") +
                ", flight=" + (flight != null ? flight.getFlightNumber() : "N/A") +
                ", seat=" + (seat != null ? seat.getSeatIdentifier() : "N/A") +
                '}';
    }
}
