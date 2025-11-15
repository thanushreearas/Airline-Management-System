package service;

import dao.AirlineDAO;
import java.sql.SQLException;
import java.util.List;
import model.Airline;
import util.InputUtil;

public class AirlineService {
    private AirlineDAO airlineDAO;

    public AirlineService() {
        this.airlineDAO = new AirlineDAO();
    }

    public void menu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n==== Airline Management ====");
            System.out.println("1. Add Airline");
            System.out.println("2. View Airlines");
            System.out.println("3. Delete Airline");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose option: ");
            int choice = InputUtil.readInt();

            switch (choice) {
                case 1 -> addAirline();
                case 2 -> viewAirlines();
                case 3 -> deleteAirline();
                case 0 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addAirline() {
        System.out.print("Enter airline name: ");
        String name = InputUtil.readLine();
        if (name.isEmpty()) {
            System.out.println("Airline name cannot be empty.");
            return;
        }

        System.out.print("Enter airline code: ");
        String code = InputUtil.readLine();
        if (code.isEmpty()) {
            System.out.println("Airline code cannot be empty.");
            return;
        }

        try {
            if (airlineDAO.airlineExists(name, code)) {
                System.out.println("Airline with this name or code already exists.");
                return;
            }

            Airline airline = new Airline(name, code);
            airlineDAO.addAirline(airline);
            System.out.println("Airline added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding airline: " + e.getMessage());
        }
    }

    private void viewAirlines() {
        try {
            List<Airline> airlines = airlineDAO.getAllAirlines();
            if (airlines.isEmpty()) {
                System.out.println("No airlines found.");
                return;
            }
            System.out.println("\n==== Airlines ====");
            for (Airline airline : airlines) {
                System.out.println(airline);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving airlines: " + e.getMessage());
        }
    }

    private void deleteAirline() {
        try {
            List<Airline> airlines = airlineDAO.getAllAirlines();
            if (airlines.isEmpty()) {
                System.out.println("No airlines to delete.");
                return;
            }
            viewAirlines();
            System.out.print("Enter airline ID to delete: ");
            int id = InputUtil.readInt();

            boolean found = airlineDAO.deleteAirline(id);
            if (found) {
                System.out.println("Airline deleted successfully!");
            } else {
                System.out.println("Airline not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting airline: " + e.getMessage());
        }
    }

    public List<Airline> getAirlines() {
        try {
            return airlineDAO.getAllAirlines();
        } catch (SQLException e) {
            System.err.println("Error retrieving airlines: " + e.getMessage());
            return List.of(); // Return empty list
        }
    }

    public Airline getAirlineById(int id) {
        try {
            return airlineDAO.getAirlineById(id);
        } catch (SQLException e) {
            System.err.println("Error retrieving airline: " + e.getMessage());
            return null;
        }
    }

    public void addAirline(Airline airline) {
        try {
            airlineDAO.addAirline(airline);
        } catch (SQLException e) {
            System.err.println("Error adding airline: " + e.getMessage());
        }
    }

    public boolean deleteAirline(int id) {
        try {
            return airlineDAO.deleteAirline(id);
        } catch (SQLException e) {
            System.err.println("Error deleting airline: " + e.getMessage());
            return false;
        }
    }
}
