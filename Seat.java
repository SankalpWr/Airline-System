/**
 * Represents a seat in an airplane, designated by row number and position.
 * Example: 14B (row 14, position B)
 */
public class Seat {
    // Attributes
    private int rowNumber;
    private char position;
    private SeatClass seatClass;
    private boolean available;
    
    // Relationships
    private Airplane airplane;
    
    // Constructor
    public Seat(int rowNumber, char position, SeatClass seatClass) {
        this.rowNumber = rowNumber;
        this.position = position;
        this.seatClass = seatClass;
        this.available = true;
    }
    
    // Getters and Setters
    public int getRowNumber() {
        return rowNumber;
    }
    
    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }
    
    public char getPosition() {
        return position;
    }
    
    public void setPosition(char position) {
        this.position = position;
    }
    
    public SeatClass getSeatClass() {
        return seatClass;
    }
    
    public void setSeatClass(SeatClass seatClass) {
        this.seatClass = seatClass;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public Airplane getAirplane() {
        return airplane;
    }
    
    public void setAirplane(Airplane airplane) {
        this.airplane = airplane;
    }
    
    // Operations
    public String getSeatIdentifier() {
        return rowNumber + String.valueOf(position);
    }
    
    public void reserve() {
        this.available = false;
    }
    
    public void release() {
        this.available = true;
    }
    
    @Override
    public String toString() {
        return "Seat{" +
                "identifier='" + getSeatIdentifier() + '\'' +
                ", seatClass=" + seatClass +
                ", available=" + available +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return rowNumber == seat.rowNumber && 
               position == seat.position && 
               airplane.equals(seat.airplane);
    }
    
    @Override
    public int hashCode() {
        int result = rowNumber;
        result = 31 * result + (int) position;
        result = 31 * result + (airplane != null ? airplane.hashCode() : 0);
        return result;
    }
}
