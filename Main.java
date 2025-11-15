import service.*;
import util.InputUtil;

public class Main {
    public static void main(String[] args) {
        AirlineService airlineService = new AirlineService();
        FlightService flightService = new FlightService();
        PassengerService passengerService = new PassengerService();
        BookingService bookingService = new BookingService();

        boolean exit = false;
        while (!exit) {
            System.out.println("\n==== Airline Management System ====");
            System.out.println("1. Manage Airlines");
            System.out.println("2. Manage Flights");
            System.out.println("3. Manage Passengers");
            System.out.println("4. Book a Flight");
            System.out.println("5. View Bookings");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = InputUtil.readInt();

            switch (choice) {
                case 1 -> airlineService.menu();
                case 2 -> flightService.menu(airlineService);
                case 3 -> passengerService.menu();
                case 4 -> bookingService.menu(passengerService, flightService);
                case 5 -> bookingService.viewBookings();
                case 0 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Thank you for using Airline Management System!");
    }
}
