package server;

import com.sun.net.httpserver.HttpServer;
import controller.AirlineController;
import controller.BookingController;
import controller.DashboardController;
import controller.FlightController;
import controller.PassengerController;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.logging.Level;
import java.util.logging.Logger;
import service.*;

public class AirlineHttpServer {
    private static final int PORT = 8080;
    private static final Logger logger = Logger.getLogger(AirlineHttpServer.class.getName());
    private HttpServer server;
    
    // Services
    private final AirlineService airlineService;

    public AirlineHttpServer() {
        // Initialize services
        airlineService = new AirlineService();
    }

    public void start() throws IOException {
        server = com.sun.net.httpserver.HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Register controllers
        server.createContext("/api/airlines", new AirlineController(airlineService));
        server.createContext("/api/dashboard", new DashboardController());
        server.createContext("/api/flights", new FlightController());
        server.createContext("/api/passengers", new PassengerController());
        server.createContext("/api/bookings", new BookingController());
        
        // Serve static files (frontend)
        server.createContext("/", new StaticFileHandler());
        
        server.setExecutor(null); // Use default executor
        server.start();
        
        logger.info(String.format("Server started on http://localhost:%d", PORT));
        logger.info(String.format("Frontend available at: http://localhost:%d/frontend/", PORT));
        logger.info(String.format("API endpoints available at: http://localhost:%d/api/", PORT));
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
            logger.info("Server stopped");
        }
    }

    public static void main(String[] args) {
        AirlineHttpServer httpServer = new AirlineHttpServer();
        try {
            httpServer.start();

            // Keep the server running
            logger.info("Press Enter to stop the server...");
            System.in.read();

            httpServer.stop();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error starting server: " + e.getMessage(), e);
        }
    }
}
