/**
 * Enumeration representing the status of a reservation.
 */
public enum ReservationStatus {
    CONFIRMED("Confirmed"),
    PENDING("Pending"),
    CANCELLED("Cancelled"),
    CHECKED_IN("Checked In");
    
    private final String displayName;
    
    ReservationStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public boolean isActive() {
        return this == CONFIRMED || this == CHECKED_IN;
    }
    
    public boolean canBeCancelled() {
        return this == CONFIRMED || this == PENDING;
    }
    
    public boolean canCheckIn() {
        return this == CONFIRMED;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
