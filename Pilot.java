/**
 * Represents a pilot employed by an airline who can operate flights.
 */
public class Pilot {
    // Attributes
    private String pilotId;
    private String firstName;
    private String lastName;
    private String licenseNumber;
    private PilotRank rank;
    
    // Relationships
    private Airline employer;
    
    // Constructor
    public Pilot(String pilotId, String firstName, String lastName, 
                 String licenseNumber, PilotRank rank) {
        this.pilotId = pilotId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.licenseNumber = licenseNumber;
        this.rank = rank;
    }
    
    // Getters and Setters
    public String getPilotId() {
        return pilotId;
    }
    
    public void setPilotId(String pilotId) {
        this.pilotId = pilotId;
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
    
    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
    public PilotRank getRank() {
        return rank;
    }
    
    public void setRank(PilotRank rank) {
        this.rank = rank;
    }
    
    public Airline getEmployer() {
        return employer;
    }
    
    public void setEmployer(Airline employer) {
        this.employer = employer;
    }
    
    // Operations
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public boolean isQualifiedFor(Airplane airplane) {
        // Logic to check if pilot is qualified for the airplane type
        // This would typically check certifications, training, etc.
        // For now, return true as a placeholder
        return true;
    }
    
    public boolean canBeFirstPilot() {
        return rank == PilotRank.CAPTAIN;
    }
    
    public boolean canBeSecondPilot() {
        return rank == PilotRank.FIRST_OFFICER || rank == PilotRank.SECOND_OFFICER;
    }
    
    @Override
    public String toString() {
        return "Pilot{" +
                "pilotId='" + pilotId + '\'' +
                ", name='" + getFullName() + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", rank=" + rank +
                ", employer=" + (employer != null ? employer.getName() : "N/A") +
                '}';
    }
}
