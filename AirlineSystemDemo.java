import java.time.LocalDateTime;

/**
 * Demonstration program for the Airline Reservation System.
 * Shows how all classes work together to create a functional reservation system.
 */
public class AirlineSystemDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Airline Reservation System Demo ===\n");
        
        // 1. Create an Airline
        System.out.println("1. Creating Airline...");
        Airline deltaAirlines = new Airline("DL", "Delta Air Lines", "USA");
        System.out.println("   Created: " + deltaAirlines);
        
        // 2. Create Cities and Airports
        System.out.println("\n2. Setting up Cities and Airports...");
        City atlanta = new City("Atlanta", "USA", "Georgia");
        Airport atl = new Airport("ATL", "Hartsfield-Jackson Atlanta International", "EST");
        atlanta.addAirport(atl);
        System.out.println("   Created: " + atl);
        
        City losAngeles = new City("Los Angeles", "USA", "California");
        Airport lax = new Airport("LAX", "Los Angeles International Airport", "PST");
        losAngeles.addAirport(lax);
        System.out.println("   Created: " + lax);
        
        // 3. Create an Airplane with Seats
        System.out.println("\n3. Creating Airplane with Seats...");
        Airplane boeing737 = new Airplane("N12345", "737-800", "Boeing");
        
        // Add First Class seats (rows 1-5)
        for (int row = 1; row <= 5; row++) {
            for (char pos = 'A'; pos <= 'D'; pos++) {
                Seat seat = new Seat(row, pos, SeatClass.FIRST_CLASS);
                boeing737.addSeat(seat);
            }
        }
        
        // Add Economy seats (rows 6-30)
        for (int row = 6; row <= 30; row++) {
            for (char pos = 'A'; pos <= 'F'; pos++) {
                Seat seat = new Seat(row, pos, SeatClass.ECONOMY);
                boeing737.addSeat(seat);
            }
        }
        
        System.out.println("   Created: " + boeing737);
        System.out.println("   Total Seats: " + boeing737.getTotalSeats());
        System.out.println("   First Class Seats: 20, Economy Seats: " + 
                          (boeing737.getTotalSeats() - 20));
        
        // 4. Create and Employ Pilots
        System.out.println("\n4. Creating and Employing Pilots...");
        Pilot captain = new Pilot("P001", "John", "Smith", "ATP-12345", 
                                  PilotRank.CAPTAIN);
        Pilot firstOfficer = new Pilot("P002", "Jane", "Doe", "CPL-67890", 
                                       PilotRank.FIRST_OFFICER);
        
        deltaAirlines.employPilot(captain);
        deltaAirlines.employPilot(firstOfficer);
        
        System.out.println("   Employed: " + captain);
        System.out.println("   Employed: " + firstOfficer);
        
        // 5. Create a Flight
        System.out.println("\n5. Creating Flight...");
        LocalDateTime departureTime = LocalDateTime.of(2024, 3, 15, 10, 30);
        LocalDateTime arrivalTime = LocalDateTime.of(2024, 3, 15, 14, 45);
        
        Flight flight101 = new Flight("DL101", departureTime, arrivalTime);
        flight101.setDepartureAirport(atl);
        flight101.setArrivalAirport(lax);
        
        deltaAirlines.addFlight(flight101);
        atl.addFlight(flight101);
        lax.addFlight(flight101);
        
        // Assign airplane to flight
        flight101.assignAirplane(boeing737);
        
        // Assign pilots to flight
        flight101.assignPilots(captain, firstOfficer);
        
        System.out.println("   Created: " + flight101);
        System.out.println("   First Pilot: " + flight101.getFirstPilot().getFullName() + 
                          " (" + flight101.getFirstPilot().getRank() + ")");
        System.out.println("   Second Pilot: " + flight101.getSecondPilot().getFullName() + 
                          " (" + flight101.getSecondPilot().getRank() + ")");
        System.out.println("   Equipment: " + boeing737.getModel());
        
        // 6. Create Passengers
        System.out.println("\n6. Creating Passengers...");
        Passenger passenger1 = new Passenger("PAS001", "Bob", "Johnson",
            "bob.johnson@email.com", "555-1234", "P123456");
        Passenger passenger2 = new Passenger("PAS002", "Alice", "Williams",
            "alice.williams@email.com", "555-5678", "P789012");
        Passenger passenger3 = new Passenger("PAS003", "Charlie", "Brown",
            "charlie.brown@email.com", "555-9012", "P345678");
        
        System.out.println("   Created: " + passenger1);
        System.out.println("   Created: " + passenger2);
        System.out.println("   Created: " + passenger3);
        
        // 7. Make Reservations (Ternary Relationship Demo)
        System.out.println("\n7. Making Reservations (Passenger-Seat-Flight)...");
        
        // Passenger 1 books First Class seat 2A
        Seat seat2A = boeing737.getSeat(2, 'A');
        Reservation reservation1 = passenger1.makeReservation(flight101, seat2A);
        reservation1.setPrice(850.00);
        reservation1.confirmReservation();
        System.out.println("   ✓ " + passenger1.getFullName() + " booked seat " + 
                          seat2A.getSeatIdentifier() + " (" + seat2A.getSeatClass() + 
                          ") - $" + reservation1.getPrice());
        
        // Passenger 2 books Economy seat 14B
        Seat seat14B = boeing737.getSeat(14, 'B');
        Reservation reservation2 = passenger2.makeReservation(flight101, seat14B);
        reservation2.setPrice(320.00);
        reservation2.confirmReservation();
        System.out.println("   ✓ " + passenger2.getFullName() + " booked seat " + 
                          seat14B.getSeatIdentifier() + " (" + seat14B.getSeatClass() + 
                          ") - $" + reservation2.getPrice());
        
        // Passenger 3 books Economy seat 20F
        Seat seat20F = boeing737.getSeat(20, 'F');
        Reservation reservation3 = passenger3.makeReservation(flight101, seat20F);
        reservation3.setPrice(320.00);
        reservation3.confirmReservation();
        System.out.println("   ✓ " + passenger3.getFullName() + " booked seat " + 
                          seat20F.getSeatIdentifier() + " (" + seat20F.getSeatClass() + 
                          ") - $" + reservation3.getPrice());
        
        // 8. Display Reservation Details
        System.out.println("\n8. Detailed Reservation Information...");
        System.out.println("\n" + reservation1.getReservationDetails());
        System.out.println("\n" + reservation2.getReservationDetails());
        
        // 9. Check seat availability
        System.out.println("\n9. Checking Seat Availability...");
        System.out.println("   Seat 2A available? " + seat2A.isAvailable());
        System.out.println("   Seat 14B available? " + seat14B.isAvailable());
        System.out.println("   Seat 15A available? " + 
                          boeing737.getSeat(15, 'A').isAvailable());
        
        // 10. Flight Statistics
        System.out.println("\n10. Flight Statistics...");
        System.out.println("   Flight: " + flight101.getFlightNumber());
        System.out.println("   Route: " + atl.getAirportCode() + " → " + 
                          lax.getAirportCode());
        System.out.println("   Total Reservations: " + flight101.getReservations().size());
        System.out.println("   Available Seats: " + boeing737.getAvailableSeats().size() + 
                          " / " + boeing737.getTotalSeats());
        
        // 11. Demonstrate Reservation Cancellation
        System.out.println("\n11. Demonstrating Reservation Cancellation...");
        System.out.println("   Cancelling reservation for " + passenger3.getFullName());
        passenger3.cancelReservation(reservation3);
        System.out.println("   Reservation Status: " + reservation3.getStatus());
        System.out.println("   Seat 20F now available? " + seat20F.isAvailable());
        
        // 12. Summary
        System.out.println("\n12. System Summary...");
        System.out.println("   Airlines: 1");
        System.out.println("   Flights: " + deltaAirlines.getFlights().size());
        System.out.println("   Airports: 2");
        System.out.println("   Pilots: " + deltaAirlines.getPilots().size());
        System.out.println("   Passengers: 3");
        System.out.println("   Active Reservations: " + 
                          flight101.getReservations().stream()
                              .filter(Reservation::isActive)
                              .count());
        
        System.out.println("\n=== Demo Complete ===");
        System.out.println("\nKey Features Demonstrated:");
        System.out.println("✓ Airline operates flights");
        System.out.println("✓ Airline employs pilots");
        System.out.println("✓ Flights have two pilots (first and second)");
        System.out.println("✓ Flights depart from and arrive at airports");
        System.out.println("✓ Airports are located in cities");
        System.out.println("✓ Flights use airplanes as equipment");
        System.out.println("✓ Airplanes contain seats");
        System.out.println("✓ Seats identified by row and position (e.g., 14B)");
        System.out.println("✓ Ternary relationship: Passenger occupies Seat on Flight");
        System.out.println("✓ Reservations can be confirmed and cancelled");
        System.out.println("✓ All multiplicities properly enforced");
    }
}
