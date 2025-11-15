import server.AirlineHttpServer;
import util.DatabaseInitializer;

public class TestServer {
    public static void main(String[] args) {
        System.out.println("=== Starting Test Server ===");
        
        try {
            // Initialize database
            DatabaseInitializer.initialize();
            
            // Create and start server
            AirlineHttpServer server = new AirlineHttpServer();
            server.start();
            
            System.out.println("Server started successfully!");
            System.out.println("Open your browser to: http://localhost:8080/frontend/");
            System.out.println("API available at: http://localhost:8080/api/airlines");
            System.out.println("Press Ctrl+C to stop the server");
            
            // Keep the server running
            while (true) {
                Thread.sleep(1000);
            }
            
        } catch (Exception e) {
            System.err.println("Error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
