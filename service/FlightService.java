package service;

import java.util.ArrayList;
import java.util.List;
import model.Airline;
import model.Flight;
import util.InputUtil;

public class FlightService {
    private List<Flight> flights = new ArrayList<>();

    public void menu(AirlineService airlineService) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n==== Flight Management ====");
            System.out.println("1. Add Flight");
            System.out.println("2. View Flights");
            System.out.println("3. Delete Flight");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose option: ");
            int choice = InputUtil.readInt();

            switch (choice) {
                case 1 -> addFlight(airlineService);
                case 2 -> viewFlights();
                case 3 -> deleteFlight();
                case 0 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addFlight(AirlineService airlineService) {
        if (airlineService.getAirlines().isEmpty()) {
            System.out.println("No airlines available. Please add an airline first.");
            return;
        }

        System.out.print("Enter flight code: ");
        String code = InputUtil.readLine();
        if (code.isEmpty()) {
            System.out.println("Flight code cannot be empty.");
            return;
        }

        System.out.print("Enter source: ");
        String source = InputUtil.readLine();
        if (source.isEmpty()) {
            System.out.println("Source cannot be empty.");
            return;
        }

        System.out.print("Enter destination: ");
        String destination = InputUtil.readLine();
        if (destination.isEmpty()) {
            System.out.println("Destination cannot be empty.");
            return;
        }

        System.out.println("\nAvailable Airlines:");
        for (Airline airline : airlineService.getAirlines()) {
            System.out.println(airline);
        }
        System.out.print("Enter airline ID: ");
        int airlineId = InputUtil.readInt();

        Airline airline = airlineService.getAirlineById(airlineId);
        if (airline == null) {
            System.out.println("Invalid airline ID.");
            return;
        }

        flights.add(new Flight(code, source, destination, airline));
        System.out.println("Flight added successfully!");
    }

    private void viewFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights found.");
            return;
        }
        System.out.println("\n==== Flights ====");
        for (Flight flight : flights) {
            System.out.println(flight);
        }
    }

    private void deleteFlight() {
        if (flights.isEmpty()) {
            System.out.println("No flights to delete.");
            return;
        }
        viewFlights();
        System.out.print("Enter flight ID to delete: ");
        int id = InputUtil.readInt();
        
        boolean found = flights.removeIf(flight -> flight.getId() == id);
        if (found) {
            System.out.println("Flight deleted successfully!");
        } else {
            System.out.println("Flight not found.");
        }
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public Flight getFlightById(int id) {
        return flights.stream()
                .filter(flight -> flight.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
