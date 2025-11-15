package model;

public class Flight {
    private static int counter = 1;
    private final int id;
    private final String code;
    private final String source;
    private final String destination;
    private final Airline airline;
    private String departureTime;
    private String arrivalTime;
    private int capacity;
    private double price;

    public Flight(String code, String source, String destination, Airline airline) {
        this.id = counter++;
        this.code = code;
        this.source = source;
        this.destination = destination;
        this.airline = airline;
        this.departureTime = "";
        this.arrivalTime = "";
        this.capacity = 0;
        this.price = 0.0;
    }

    public Flight(String code, String source, String destination, Airline airline,
                  String departureTime, String arrivalTime, int capacity, double price) {
        this.id = counter++;
        this.code = code;
        this.source = source;
        this.destination = destination;
        this.airline = airline;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
        this.price = price;
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public Airline getAirline() { return airline; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public int getCapacity() { return capacity; }
    public double getPrice() { return price; }

    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Flight ID: " + id + ", Code: " + code + ", " + source + " -> " + destination +
                ", Airline: " + airline.getName() + ", Departure: " + departureTime +
                ", Arrival: " + arrivalTime + ", Capacity: " + capacity + ", Price: $" + price;
    }
}