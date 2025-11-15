import util.DatabaseConnection;
import util.DatabaseInitializer;
import dao.AirlineDAO;
import model.Airline;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class TestMySQLConnection {
    public static void main(String[] args) {
        System.out.println("=== MySQL Connection Test ===");
        
        try {
            // Test basic connection
            System.out.println("1. Testing MySQL connection...");
            Connection conn = DatabaseConnection.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Successfully connected to MySQL database!");
                System.out.println("Database URL: " + conn.getMetaData().getURL());
                System.out.println("Database Product: " + conn.getMetaData().getDatabaseProductName());
                System.out.println("Database Version: " + conn.getMetaData().getDatabaseProductVersion());
            } else {
                System.out.println("✗ Failed to connect to MySQL database");
                return;
            }
            
            // Test DAO operations
            System.out.println("\n2. Testing DAO operations...");
            AirlineDAO airlineDAO = new AirlineDAO();
            
            try {
                List<Airline> airlines = airlineDAO.getAllAirlines();
                System.out.println("✓ Successfully retrieved " + airlines.size() + " airlines from database");
                
                if (!airlines.isEmpty()) {
                    System.out.println("\nAirlines in database:");
                    for (Airline airline : airlines) {
                        System.out.println("  - " + airline);
                    }
                } else {
                    System.out.println("⚠ No airlines found in database. Make sure to run mysql_schema.sql first.");
                }
                
            } catch (SQLException e) {
                System.out.println("✗ Error accessing airlines table: " + e.getMessage());
                System.out.println("Make sure you have run the mysql_schema.sql script in MySQL Workbench");
            }
            
            System.out.println("\n=== Test Complete ===");
            
        } catch (SQLException e) {
            System.out.println("✗ Database connection failed: " + e.getMessage());
            System.out.println("\nPossible solutions:");
            System.out.println("1. Make sure MySQL server is running");
            System.out.println("2. Check database credentials in database/config.properties");
            System.out.println("3. Make sure the 'airline_management' database exists");
            System.out.println("4. Run mysql_schema.sql in MySQL Workbench");
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection();
        }
    }
}
