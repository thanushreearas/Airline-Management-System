package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.DatabaseConnection;

public class BookingController implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        // Handle CORS preflight
        if ("OPTIONS".equals(method)) {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.sendResponseHeaders(200, -1);
            return;
        }

        if ("GET".equals(method)) {
            handleGetBookings(exchange);
        } else if ("POST".equals(method)) {
            handleAddBooking(exchange);
        } else if ("DELETE".equals(method)) {
            handleDeleteBooking(exchange);
        } else {
            // Method not allowed
            exchange.sendResponseHeaders(405, -1);
        }
    }

    private void handleGetBookings(HttpExchange exchange) throws IOException {
        try {
            String sql = """
                SELECT b.*, p.name as passenger_name, p.email as passenger_email,
                       f.flight_number, a.name as airline_name, f.origin, f.destination
                FROM bookings b 
                JOIN passengers p ON b.passenger_id = p.id
                JOIN flights f ON b.flight_id = f.id
                JOIN airlines a ON f.airline_id = a.id
                ORDER BY b.id
                """;
            
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                
                StringBuilder jsonBuilder = new StringBuilder();
                jsonBuilder.append("[");
                
                boolean first = true;
                while (rs.next()) {
                    if (!first) {
                        jsonBuilder.append(",");
                    }
                    first = false;
                    
                    jsonBuilder.append("{")
                        .append("\"id\":").append(rs.getInt("id")).append(",")
                        .append("\"passengerId\":").append(rs.getInt("passenger_id")).append(",")
                        .append("\"passengerName\":\"").append(rs.getString("passenger_name")).append("\",")
                        .append("\"passengerEmail\":\"").append(rs.getString("passenger_email")).append("\",")
                        .append("\"flightId\":").append(rs.getInt("flight_id")).append(",")
                        .append("\"flightNumber\":\"").append(rs.getString("flight_number")).append("\",")
                        .append("\"airlineName\":\"").append(rs.getString("airline_name")).append("\",")
                        .append("\"origin\":\"").append(rs.getString("origin")).append("\",")
                        .append("\"destination\":\"").append(rs.getString("destination")).append("\",")
                        .append("\"bookingDate\":\"").append(rs.getDate("booking_date")).append("\",")
                        .append("\"status\":\"").append(rs.getString("status")).append("\",")
                        .append("\"totalPrice\":").append(rs.getDouble("total_price"))
                        .append("}");
                }
                
                jsonBuilder.append("]");
                String jsonResponse = jsonBuilder.toString();

                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                OutputStream os = exchange.getResponseBody();
                os.write(jsonResponse.getBytes());
                os.close();
            }

        } catch (SQLException e) {
            String errorResponse = "{\"error\":\"Database error: " + e.getMessage().replace("\"", "\\\"") + "\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(500, errorResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes());
            os.close();
        }
    }

    private void handleAddBooking(HttpExchange exchange) throws IOException {
        try {
            // Read request body
            String requestBody = new String(exchange.getRequestBody().readAllBytes());

            // Parse JSON manually (simple parsing)
            // Expected format: {"passengerId":1,"flightId":2,"status":"CONFIRMED","totalPrice":299.99}

            // Extract values from JSON (simple string parsing)
            int passengerId = extractIntFromJson(requestBody, "passengerId");
            int flightId = extractIntFromJson(requestBody, "flightId");
            String status = extractStringFromJson(requestBody, "status", "CONFIRMED");
            double totalPrice = extractDoubleFromJson(requestBody, "totalPrice");

            String sql = "INSERT INTO bookings (passenger_id, flight_id, booking_date, status, total_price) VALUES (?, ?, CURDATE(), ?, ?)";

            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, passengerId);
                stmt.setInt(2, flightId);
                stmt.setString(3, status);
                stmt.setDouble(4, totalPrice);

                int rowsAffected = stmt.executeUpdate();

                String jsonResponse;
                if (rowsAffected > 0) {
                    jsonResponse = "{\"success\":true,\"message\":\"Booking added successfully\"}";
                } else {
                    jsonResponse = "{\"success\":false,\"message\":\"Failed to add booking\"}";
                }

                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                OutputStream os = exchange.getResponseBody();
                os.write(jsonResponse.getBytes());
                os.close();
            }

        } catch (Exception e) {
            String errorResponse = "{\"error\":\"Failed to add booking: " + e.getMessage().replace("\"", "\\\"") + "\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(500, errorResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes());
            os.close();
        }
    }

    private void handleDeleteBooking(HttpExchange exchange) throws IOException {
        try {
            // Extract booking ID from URL path
            String path = exchange.getRequestURI().getPath();
            String[] pathParts = path.split("/");

            if (pathParts.length >= 4) {
                int bookingId = Integer.parseInt(pathParts[3]); // /api/bookings/{id}

                String sql = "DELETE FROM bookings WHERE id = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setInt(1, bookingId);
                    int rowsAffected = stmt.executeUpdate();

                    String jsonResponse;
                    if (rowsAffected > 0) {
                        jsonResponse = "{\"success\":true,\"message\":\"Booking deleted successfully\"}";
                    } else {
                        jsonResponse = "{\"success\":false,\"message\":\"Booking not found\"}";
                    }

                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                    exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                    OutputStream os = exchange.getResponseBody();
                    os.write(jsonResponse.getBytes());
                    os.close();
                }
            } else {
                throw new IllegalArgumentException("Invalid booking ID");
            }

        } catch (Exception e) {
            String errorResponse = "{\"error\":\"Failed to delete booking: " + e.getMessage().replace("\"", "\\\"") + "\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(500, errorResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes());
            os.close();
        }
    }

    // Helper methods for simple JSON parsing
    private int extractIntFromJson(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*(\\d+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return Integer.parseInt(m.group(1));
        }
        throw new IllegalArgumentException("Key " + key + " not found in JSON");
    }

    private double extractDoubleFromJson(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*([\\d.]+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return Double.parseDouble(m.group(1));
        }
        throw new IllegalArgumentException("Key " + key + " not found in JSON");
    }

    private String extractStringFromJson(String json, String key, String defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]+)\"";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        return defaultValue;
    }
}
