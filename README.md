# Airline Reservation System - UML Class Diagram and Java Implementation

## Project Overview
This project implements a comprehensive airline reservation system based on UML class diagram design. The system models the core entities and relationships in the airline industry, including airlines, flights, airports, airplanes, seats, pilots, passengers, and reservations.

## Design Features

### 1. Core Classes

#### **Airline**
- Represents an airline company
- Operates multiple flights
- Employs multiple pilots
- Identified by airline code

#### **Flight**
- Identified by flight number
- Has departure and arrival date/time
- Departs from and arrives at airports
- Operated by one airline
- Uses one airplane as equipment
- Has exactly two pilots (first pilot and second pilot)
- Both pilots must be employed by the operating airline
- Can have multiple reservations

#### **Airport**
- Identified by airport code (e.g., ATL for Atlanta)
- Located in exactly one city
- Can have multiple departing and arriving flights
- Has a timezone attribute

#### **City**
- Located in a country with state/province information
- Can contain multiple airports

#### **Airplane**
- Represents flight equipment
- Has a registration number, model, and manufacturer
- Contains multiple seats (composition relationship)
- Used by multiple flights

#### **Seat**
- Identified by row number and position (e.g., 14B)
- Has a seat class (First Class, Business, Premium Economy, Economy)
- Belongs to exactly one airplane (composition)
- Can be available or occupied

#### **Pilot**
- Has a unique pilot ID and license number
- Employed by exactly one airline
- Has a rank (Captain, First Officer, Second Officer)
- Can pilot multiple flights

#### **Passenger**
- Has passenger ID and personal information
- Can make multiple reservations
- Contains passport information for international travel

#### **Reservation**
- Models the ternary relationship: Passenger occupies Seat on Flight
- Has a unique reservation number
- Tracks booking date, status, and price
- Links exactly one passenger, one seat, and one flight

### 2. Enumerations

#### **SeatClass**
- FIRST_CLASS
- BUSINESS_CLASS
- PREMIUM_ECONOMY
- ECONOMY

#### **FlightStatus**
- SCHEDULED
- BOARDING
- DEPARTED
- IN_FLIGHT
- ARRIVED
- DELAYED
- CANCELLED

#### **PilotRank**
- CAPTAIN
- FIRST_OFFICER
- SECOND_OFFICER

#### **ReservationStatus**
- CONFIRMED
- PENDING
- CANCELLED
- CHECKED_IN

### 3. Key Relationships and Multiplicities

| Relationship | Multiplicity | Type | Description |
|-------------|-------------|------|-------------|
| Airline → Flight | 1 to 0..* | Association | One airline operates zero or more flights |
| Airline → Pilot | 1 to 0..* | Association | One airline employs zero or more pilots |
| Flight → Airport (depart) | 0..* to 1 | Association | Flights depart from one airport |
| Flight → Airport (arrive) | 0..* to 1 | Association | Flights arrive at one airport |
| Airport → City | 0..* to 1 | Association | Airports are located in one city |
| Flight → Airplane | 0..* to 1 | Association | Flights use one airplane |
| Flight → Pilot (first) | 1 to 1 | Association | Each flight has exactly one first pilot |
| Flight → Pilot (second) | 1 to 1 | Association | Each flight has exactly one second pilot |
| Airplane → Seat | 1 to 1..* | Composition | Airplane contains one or more seats |
| Reservation → Passenger | 1 to 1 | Association | Each reservation is made by one passenger |
| Reservation → Flight | 1 to 1 | Association | Each reservation is for one flight |
| Reservation → Seat | 1 to 1 | Association | Each reservation is for one seat |

### 4. Design Decisions

#### **Ternary Relationship**
The requirement "a passenger occupies a seat on a flight" represents a ternary relationship. This is implemented through the **Reservation** class, which connects:
- One Passenger
- One Seat  
- One Flight

This design ensures that:
- A passenger can have multiple reservations (different seats on different flights)
- A seat can be reserved by different passengers on different flights
- Each reservation is unique and tracks the complete booking information

#### **Pilot Assignment**
- Each flight requires exactly two pilots (first and second pilot)
- Both pilots must be employed by the airline operating the flight
- This is enforced in the `assignPilots()` method with validation

#### **Composition vs Association**
- Airplane and Seat use **composition** (strong ownership)
  - Seats cannot exist without an airplane
  - When an airplane is removed, its seats are also removed
- Other relationships use **association** (weaker coupling)

## File Structure

```
airline-system/
├── Airline.java              # Airline entity
├── Flight.java               # Flight entity
├── Airport.java              # Airport entity
├── City.java                 # City entity
├── Airplane.java             # Airplane entity
├── Seat.java                 # Seat entity
├── Pilot.java                # Pilot entity
├── Passenger.java            # Passenger entity
├── Reservation.java          # Reservation entity (ternary relationship)
├── SeatClass.java            # Enumeration for seat classes
├── FlightStatus.java         # Enumeration for flight statuses
├── PilotRank.java            # Enumeration for pilot ranks
├── ReservationStatus.java    # Enumeration for reservation statuses
├── AirlineSystemDemo.java    # Demonstration program
└── README.md                 # This file
```

## How to Compile and Run

### Compilation
```bash
javac *.java
```

### Run Demo
```bash
java AirlineSystemDemo
```

## Usage Examples

### Creating an Airline and Flights
```java
Airline deltaAirlines = new Airline("DL", "Delta Air Lines", "USA");

Flight flight101 = new Flight("DL101", 
    LocalDateTime.of(2024, 3, 15, 10, 30),
    LocalDateTime.of(2024, 3, 15, 14, 45));

deltaAirlines.addFlight(flight101);
```

### Setting Up Airports and Cities
```java
City atlanta = new City("Atlanta", "USA", "Georgia");
Airport atl = new Airport("ATL", "Hartsfield-Jackson Atlanta International", "EST");
atlanta.addAirport(atl);
```

### Creating Airplane with Seats
```java
Airplane boeing737 = new Airplane("N12345", "737-800", "Boeing");

for (int row = 1; row <= 30; row++) {
    for (char pos = 'A'; pos <= 'F'; pos++) {
        SeatClass seatClass = (row <= 5) ? SeatClass.FIRST_CLASS : SeatClass.ECONOMY;
        Seat seat = new Seat(row, pos, seatClass);
        boeing737.addSeat(seat);
    }
}
```

### Employing Pilots
```java
Pilot captain = new Pilot("P001", "John", "Smith", "ATP-12345", PilotRank.CAPTAIN);
Pilot firstOfficer = new Pilot("P002", "Jane", "Doe", "CPL-67890", PilotRank.FIRST_OFFICER);

deltaAirlines.employPilot(captain);
deltaAirlines.employPilot(firstOfficer);

flight101.assignPilots(captain, firstOfficer);
```

### Making a Reservation
```java
Passenger passenger = new Passenger("PAS001", "Bob", "Johnson",
    "bob@email.com", "555-1234", "P123456");

Seat seat14B = boeing737.getSeat(14, 'B');
Reservation reservation = passenger.makeReservation(flight101, seat14B);
reservation.confirmReservation();
```

## Key Implementation Notes

1. **Bidirectional Relationships**: Most relationships are bidirectional and maintain consistency on both sides.

2. **Validation**: The system includes validation logic:
   - Pilots must be employed by the operating airline
   - Seats must be available before reservation
   - Proper state transitions for reservations

3. **Encapsulation**: All attributes are private with appropriate getters/setters.

4. **Business Logic**: Classes include relevant business methods beyond simple getters/setters.

5. **Data Integrity**: The design ensures referential integrity through proper relationship management.

## Assignment Requirements Fulfilled

✅ **UML Class Diagram**: Complete diagram showing all classes, relationships, and multiplicities  
✅ **Classes**: All necessary classes identified (9 main classes + 4 enumerations)  
✅ **Relationships**: Proper use of associations, compositions, and ternary relationships  
✅ **Attributes**: Suitable attributes for each class  
✅ **Operations**: Appropriate methods for each class  
✅ **Multiplicities**: All relationships specify correct multiplicities  
✅ **Ternary Relationship**: Properly modeled through Reservation class  
✅ **Java Declarations**: Complete Java implementation for all classes  

## Diagram Files

- `airline_uml_diagram.png` - High-resolution PNG diagram (300 DPI)
- `airline_uml_diagram.pdf` - PDF version of the diagram
- `airline_uml_diagram.html` - Interactive HTML version with Mermaid rendering

## Author Notes

This implementation provides a solid foundation for an airline reservation system. The design follows object-oriented principles and can be extended with additional features such as:
- Payment processing
- Frequent flyer programs
- Baggage tracking
- Flight crew scheduling
- Maintenance records
- Multi-city itineraries

---
**Total Points**: 15 (10 for UML Diagram + 5 for Java Declarations)
