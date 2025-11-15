import server.AirlineHttpServer;
import util.DatabaseInitializer;

public class StartServer {
    public static void main(String[] args) {
        System.out.println("=== Starting Airline Management Web Server ===");
        
        try {
            // Initialize database
            System.out.println("Initializing database...");
            DatabaseInitializer.initialize();
            
            // Create and start server
            System.out.println("Creating HTTP server...");
            AirlineHttpServer server = new AirlineHttpServer();
            
            System.out.println("Starting server on port 8080...");
            server.start();
            
            System.out.println("✓ Server started successfully!");
            System.out.println("✓ Frontend: http://localhost:8080/frontend/");
            System.out.println("✓ API: http://localhost:8080/api/airlines");
            System.out.println("✓ Test page: http://localhost:8080/frontend/test-api.html");
            System.out.println("\nServer is running... Press Ctrl+C to stop");
            
            // Keep the server running
            while (true) {
                Thread.sleep(1000);
            }
            
        } catch (Exception e) {
            System.err.println("✗ Error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
