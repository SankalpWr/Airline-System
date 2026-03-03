/**
 * Enumeration representing the rank/position of a pilot.
 */
public enum PilotRank {
    CAPTAIN("Captain", 1),
    FIRST_OFFICER("First Officer", 2),
    SECOND_OFFICER("Second Officer", 3);
    
    private final String displayName;
    private final int rankLevel;
    
    PilotRank(String displayName, int rankLevel) {
        this.displayName = displayName;
        this.rankLevel = rankLevel;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public int getRankLevel() {
        return rankLevel;
    }
    
    public boolean canCommandFlight() {
        return this == CAPTAIN;
    }
    
    public boolean isCopilot() {
        return this == FIRST_OFFICER || this == SECOND_OFFICER;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
