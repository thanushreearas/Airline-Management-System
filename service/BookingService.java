package service;

import java.util.ArrayList;
import java.util.List;
import model.Booking;
import model.Flight;
import model.Passenger;
import util.InputUtil;

public class BookingService {
    private List<Booking> bookings = new ArrayList<>();

    public void menu(PassengerService passengerService, FlightService flightService) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n==== Booking Management ====");
            System.out.println("1. Book a Flight");
            System.out.println("2. Cancel Booking");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose option: ");
            int choice = InputUtil.readInt();

            switch (choice) {
                case 1 -> bookFlight(passengerService, flightService);
                case 2 -> cancelBooking();
                case 0 -> exit = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void bookFlight(PassengerService passengerService, FlightService flightService) {
        if (passengerService.getPassengers().isEmpty()) {
            System.out.println("No passengers available. Please add a passenger first.");
            return;
        }

        if (flightService.getFlights().isEmpty()) {
            System.out.println("No flights available. Please add a flight first.");
            return;
        }

        System.out.println("\nAvailable Passengers:");
        for (Passenger passenger : passengerService.getPassengers()) {
            System.out.println(passenger);
        }
        System.out.print("Enter passenger ID: ");
        int passengerId = InputUtil.readInt();

        Passenger passenger = passengerService.getPassengerById(passengerId);
        if (passenger == null) {
            System.out.println("Invalid passenger ID.");
            return;
        }

        System.out.println("\nAvailable Flights:");
        for (Flight flight : flightService.getFlights()) {
            System.out.println(flight);
        }
        System.out.print("Enter flight ID: ");
        int flightId = InputUtil.readInt();

        Flight flight = flightService.getFlightById(flightId);
        if (flight == null) {
            System.out.println("Invalid flight ID.");
            return;
        }

        bookings.add(new Booking(passenger, flight));
        System.out.println("Flight booked successfully!");
    }

    private void cancelBooking() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings to cancel.");
            return;
        }
        viewBookings();
        System.out.print("Enter booking ID to cancel: ");
        int id = InputUtil.readInt();
        
        boolean found = bookings.removeIf(booking -> booking.getId() == id);
        if (found) {
            System.out.println("Booking cancelled successfully!");
        } else {
            System.out.println("Booking not found.");
        }
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n==== Bookings ====");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}
