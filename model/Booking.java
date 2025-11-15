package model;

public class Booking {
    private static int counter = 1;
    private final int id;
    private final Passenger passenger;
    private final Flight flight;
    private final String bookingDate;
    private String status;

    public Booking(Passenger passenger, Flight flight) {
        this.id = counter++;
        this.passenger = passenger;
        this.flight = flight;
        this.bookingDate = java.time.LocalDate.now().toString();
        this.status = "Confirmed";
    }

    public Booking(Passenger passenger, Flight flight, String bookingDate, String status) {
        this.id = counter++;
        this.passenger = passenger;
        this.flight = flight;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public int getId() { return id; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }
    public String getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking ID: " + id + ", Passenger: " + passenger.getName() +
                ", Flight: " + flight.getCode() + " (" + flight.getSource() + " -> " + flight.getDestination() + ")" +
                ", Date: " + bookingDate + ", Status: " + status;
    }
}