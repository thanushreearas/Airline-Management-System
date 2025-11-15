import java.util.logging.Level;
import java.util.logging.Logger;
import server.AirlineHttpServer;
import util.DatabaseInitializer;
import util.InputUtil;

public class AirlineManagementLauncher {
    public static void main(String[] args) {
        System.out.println("==== Airline Management System ====");

        // Initialize database
        DatabaseInitializer.initialize();

        // Add shutdown hook to properly close database
        Runtime.getRuntime().addShutdownHook(new Thread(DatabaseInitializer::shutdown));

        System.out.println("Choose how you want to run the application:");
        System.out.println("1. Console Application (Original)");
        System.out.println("2. Web Application (Frontend + API)");
        System.out.println("3. Both (Web Server + Console Menu)");
        System.out.print("Choose option (1-3): ");

        int choice = InputUtil.readInt();
        
        switch (choice) {
            case 1 -> runConsoleApplication();
            case 2 -> runWebApplication();
            case 3 -> runBothApplications();
            default -> {
                System.out.println("Invalid choice. Starting console application...");
                runConsoleApplication();
            }
        }
    }
    
    private static void runConsoleApplication() {
        System.out.println("\n==== Starting Console Application ====");
        Main.main(new String[]{});
    }
    
    private static void runWebApplication() {
        System.out.println("\n==== Starting Web Application ====");
        AirlineHttpServer httpServer = new AirlineHttpServer();
        try {
            httpServer.start();

            System.out.println("\nWeb application is running!");
            System.out.println("Open your browser and go to: http://localhost:8080/frontend/");
            System.out.println("Press Enter to stop the server...");
            System.in.read();

            httpServer.stop();
        } catch (java.io.IOException e) {
            Logger logger = Logger.getLogger(AirlineManagementLauncher.class.getName());
            logger.log(Level.SEVERE, "Error starting web server: " + e.getMessage(), e);
        }
    }
    
    private static void runBothApplications() {
        System.out.println("\n==== Starting Both Applications ====");
        
        // Start web server in a separate thread
        Thread webServerThread = new Thread(() -> {
            AirlineHttpServer httpServer = new AirlineHttpServer();
            try {
                httpServer.start();
                System.out.println("Web application started at: http://localhost:8080/frontend/");

                // Keep the server running
                Object lock = new Object();
                synchronized (lock) {
                    while (!Thread.currentThread().isInterrupted()) {
                        lock.wait();
                    }
                }

                httpServer.stop();
            } catch (java.io.IOException | InterruptedException e) {
                System.err.println("Error in web server: " + e.getMessage());
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        webServerThread.setDaemon(true);
        webServerThread.start();
        
        // Give the server a moment to start
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\nWeb server is running in the background.");
        System.out.println("You can access the web interface at: http://localhost:8080/frontend/");
        System.out.println("\nNow starting the console application...\n");
        
        // Run console application in main thread
        runConsoleApplication();
        
        // Stop web server when console app exits
        webServerThread.interrupt();
    }
}
