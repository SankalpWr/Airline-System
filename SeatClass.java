/**
 * Enumeration representing the different classes of seats in an airplane.
 */
public enum SeatClass {
    FIRST_CLASS("First Class", 1),
    BUSINESS_CLASS("Business Class", 2),
    PREMIUM_ECONOMY("Premium Economy", 3),
    ECONOMY("Economy", 4);
    
    private final String displayName;
    private final int classLevel;
    
    SeatClass(String displayName, int classLevel) {
        this.displayName = displayName;
        this.classLevel = classLevel;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public int getClassLevel() {
        return classLevel;
    }
    
    public boolean isPremium() {
        return this == FIRST_CLASS || this == BUSINESS_CLASS;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
