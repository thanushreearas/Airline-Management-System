package util;

import model.*;
import java.util.List;

public class JsonUtil {
    
    public static String toJson(Object obj) {
        if (obj == null) {
            return "null";
        }
        
        if (obj instanceof List) {
            return listToJson((List<?>) obj);
        } else if (obj instanceof Airline) {
            return airlineToJson((Airline) obj);
        } else if (obj instanceof Flight) {
            return flightToJson((Flight) obj);
        } else if (obj instanceof Passenger) {
            return passengerToJson((Passenger) obj);
        } else if (obj instanceof Booking) {
            return bookingToJson((Booking) obj);
        }
        
        return "{}";
    }
    
    private static String listToJson(List<?> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(toJson(list.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }
    
    private static String airlineToJson(Airline airline) {
        return String.format(
            "{\"id\":%d,\"name\":\"%s\",\"code\":\"%s\"}",
            airline.getId(),
            escapeJson(airline.getName()),
            escapeJson(airline.getCode())
        );
    }
    
    private static String flightToJson(Flight flight) {
        return String.format(
            "{\"id\":%d,\"flightNumber\":\"%s\",\"airlineId\":%d,\"origin\":\"%s\",\"destination\":\"%s\",\"departureTime\":\"%s\",\"arrivalTime\":\"%s\",\"capacity\":%d,\"price\":%.2f}",
            flight.getId(),
            escapeJson(flight.getCode()),
            flight.getAirline().getId(),
            escapeJson(flight.getSource()),
            escapeJson(flight.getDestination()),
            escapeJson(flight.getDepartureTime()),
            escapeJson(flight.getArrivalTime()),
            flight.getCapacity(),
            flight.getPrice()
        );
    }
    
    private static String passengerToJson(Passenger passenger) {
        return String.format(
            "{\"id\":%d,\"name\":\"%s\",\"email\":\"%s\",\"phone\":\"%s\",\"passportNumber\":\"%s\"}",
            passenger.getId(),
            escapeJson(passenger.getName()),
            escapeJson(passenger.getEmail()),
            escapeJson(passenger.getPhone()),
            escapeJson(passenger.getPassportNumber())
        );
    }
    
    private static String bookingToJson(Booking booking) {
        return String.format(
            "{\"id\":%d,\"passengerId\":%d,\"flightId\":%d,\"bookingDate\":\"%s\",\"status\":\"%s\"}",
            booking.getId(),
            booking.getPassenger().getId(),
            booking.getFlight().getId(),
            escapeJson(booking.getBookingDate()),
            escapeJson(booking.getStatus())
        );
    }
    
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
