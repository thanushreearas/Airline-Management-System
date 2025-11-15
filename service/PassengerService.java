package service;

import java.util.ArrayList;
import java.util.List;
import model.Passenger;
import util.InputUtil;

public class PassengerService {
    private List<Passenger> passengers = new ArrayList<>();

    public void menu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n==== Passenger Management ====");
            System.out.println("1. Add Passenger");
            System.out.println("2. View Passengers");
            System.out.println("3. Delete Passenger");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose option: ");
            int choice = InputUtil.readInt();

            switch (choice) {
                case 1 -> addPassenger();
                case 2 -> viewPassengers();
                case 3 -> deletePassenger();
                case 0 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addPassenger() {
        System.out.print("Enter passenger name: ");
        String name = InputUtil.readLine();
        if (name.isEmpty()) {
            System.out.println("Passenger name cannot be empty.");
            return;
        }

        System.out.print("Enter email: ");
        String email = InputUtil.readLine();
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty.");
            return;
        }

        System.out.print("Enter phone: ");
        String phone = InputUtil.readLine();
        if (phone.isEmpty()) {
            System.out.println("Phone cannot be empty.");
            return;
        }

        passengers.add(new Passenger(name, email, phone));
        System.out.println("Passenger added successfully!");
    }

    private void viewPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers found.");
            return;
        }
        System.out.println("\n==== Passengers ====");
        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }
    }

    private void deletePassenger() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers to delete.");
            return;
        }
        viewPassengers();
        System.out.print("Enter passenger ID to delete: ");
        int id = InputUtil.readInt();
        
        boolean found = passengers.removeIf(passenger -> passenger.getId() == id);
        if (found) {
            System.out.println("Passenger deleted successfully!");
        } else {
            System.out.println("Passenger not found.");
        }
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public Passenger getPassengerById(int id) {
        return passengers.stream()
                .filter(passenger -> passenger.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
