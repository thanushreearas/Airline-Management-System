import dao.AirlineDAO;
import model.Airline;
import util.DatabaseConnection;
import util.DatabaseInitializer;

import java.util.List;

public class TestDatabase {
    public static void main(String[] args) {
        System.out.println("=== Database Connection Test ===");
        
        // Initialize database
        DatabaseInitializer.initialize();
        
        try {
            // Test airline operations
            AirlineDAO airlineDAO = new AirlineDAO();
            
            System.out.println("\n1. Testing database connection...");
            if (DatabaseConnection.testConnection()) {
                System.out.println("✓ Database connection successful");
            } else {
                System.out.println("✗ Database connection failed");
                return;
            }
            
            System.out.println("\n2. Retrieving airlines from database...");
            List<Airline> airlines = airlineDAO.getAllAirlines();
            System.out.println("Found " + airlines.size() + " airlines:");
            for (Airline airline : airlines) {
                System.out.println("  - " + airline);
            }
            
            System.out.println("\n3. Adding a new airline...");
            Airline newAirline = new Airline("Test Airways", "TST");
            airlineDAO.addAirline(newAirline);
            System.out.println("✓ Added airline: " + newAirline);
            
            System.out.println("\n4. Retrieving updated airline list...");
            airlines = airlineDAO.getAllAirlines();
            System.out.println("Now found " + airlines.size() + " airlines:");
            for (Airline airline : airlines) {
                System.out.println("  - " + airline);
            }
            
            System.out.println("\n5. Deleting test airline...");
            boolean deleted = airlineDAO.deleteAirline(newAirline.getId());
            if (deleted) {
                System.out.println("✓ Test airline deleted successfully");
            } else {
                System.out.println("✗ Failed to delete test airline");
            }
            
            System.out.println("\n=== Database Test Completed Successfully ===");
            
        } catch (Exception e) {
            System.err.println("Database test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection();
        }
    }
}
