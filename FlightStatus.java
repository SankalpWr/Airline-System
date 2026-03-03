/**
 * Enumeration representing the various states a flight can be in.
 */
public enum FlightStatus {
    SCHEDULED("Scheduled"),
    BOARDING("Boarding"),
    DEPARTED("Departed"),
    IN_FLIGHT("In Flight"),
    ARRIVED("Arrived"),
    DELAYED("Delayed"),
    CANCELLED("Cancelled");
    
    private final String displayName;
    
    FlightStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public boolean isActive() {
        return this == SCHEDULED || this == BOARDING || 
               this == DEPARTED || this == IN_FLIGHT;
    }
    
    public boolean isCompleted() {
        return this == ARRIVED || this == CANCELLED;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
