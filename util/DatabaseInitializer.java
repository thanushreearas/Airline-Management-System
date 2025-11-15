package util;

import java.io.File;

public class DatabaseInitializer {
    
    public static void initialize() {
        System.out.println("Initializing database...");
        
        // Create database directory if it doesn't exist
        File dbDir = new File("database");
        if (!dbDir.exists()) {
            dbDir.mkdirs();
            System.out.println("Created database directory");
        }
        
        // Test database connection
        if (DatabaseConnection.testConnection()) {
            System.out.println("Database connection successful");
            
            // Initialize tables if they don't exist
            try {
                DatabaseConnection.initializeTables();
                System.out.println("Database tables initialized successfully");
            } catch (Exception e) {
                System.err.println("Error initializing database tables: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("Failed to connect to database");
        }
    }
    
    public static void shutdown() {
        System.out.println("Shutting down database...");
        DatabaseConnection.closeConnection();
    }
}
