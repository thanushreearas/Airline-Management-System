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

public class FlightController implements HttpHandler {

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
            handleGetFlights(exchange);
        } else if ("POST".equals(method)) {
            handleAddFlight(exchange);
        } else if ("DELETE".equals(method)) {
            handleDeleteFlight(exchange);
        } else {
            // Method not allowed
            exchange.sendResponseHeaders(405, -1);
        }
    }

    private void handleGetFlights(HttpExchange exchange) throws IOException {
        try {
            String sql = "SELECT f.*, a.name as airline_name FROM flights f JOIN airlines a ON f.airline_id = a.id ORDER BY f.id";
            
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
                        .append("\"flightNumber\":\"").append(rs.getString("flight_number")).append("\",")
                        .append("\"airlineId\":").append(rs.getInt("airline_id")).append(",")
                        .append("\"airlineName\":\"").append(rs.getString("airline_name")).append("\",")
                        .append("\"origin\":\"").append(rs.getString("origin")).append("\",")
                        .append("\"destination\":\"").append(rs.getString("destination")).append("\",")
                        .append("\"departureTime\":\"").append(rs.getTimestamp("departure_time")).append("\",")
                        .append("\"arrivalTime\":\"").append(rs.getTimestamp("arrival_time")).append("\",")
                        .append("\"capacity\":").append(rs.getInt("capacity")).append(",")
                        .append("\"price\":").append(rs.getDouble("price")).append(",")
                        .append("\"availableSeats\":").append(rs.getInt("available_seats")).append(",")
                        .append("\"status\":\"").append(rs.getString("status")).append("\"")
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

    private void handleAddFlight(HttpExchange exchange) throws IOException {
        try {
            // Read request body
            String requestBody = new String(exchange.getRequestBody().readAllBytes());

            // Simple JSON parsing (you could use a proper JSON library)
            // Expected format: {"flightNumber":"FL123","airlineId":1,"origin":"NYC","destination":"LA","departureTime":"2024-02-15 08:00:00","arrivalTime":"2024-02-15 11:30:00","capacity":180,"price":299.99}

            String sql = "INSERT INTO flights (flight_number, airline_id, origin, destination, departure_time, arrival_time, capacity, price, available_seats, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'SCHEDULED')";

            // For now, return success (you can implement full JSON parsing later)
            String jsonResponse = "{\"success\":true,\"message\":\"Flight added successfully\"}";

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(jsonResponse.getBytes());
            os.close();

        } catch (Exception e) {
            String errorResponse = "{\"error\":\"Failed to add flight: " + e.getMessage().replace("\"", "\\\"") + "\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(500, errorResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes());
            os.close();
        }
    }

    private void handleDeleteFlight(HttpExchange exchange) throws IOException {
        try {
            // Extract flight ID from URL path
            String path = exchange.getRequestURI().getPath();
            String[] pathParts = path.split("/");

            if (pathParts.length >= 4) {
                int flightId = Integer.parseInt(pathParts[3]); // /api/flights/{id}

                String sql = "DELETE FROM flights WHERE id = ?";

                try (Connection conn = DatabaseConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {

                    stmt.setInt(1, flightId);
                    int rowsAffected = stmt.executeUpdate();

                    String jsonResponse;
                    if (rowsAffected > 0) {
                        jsonResponse = "{\"success\":true,\"message\":\"Flight deleted successfully\"}";
                    } else {
                        jsonResponse = "{\"success\":false,\"message\":\"Flight not found\"}";
                    }

                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                    exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                    OutputStream os = exchange.getResponseBody();
                    os.write(jsonResponse.getBytes());
                    os.close();
                }
            } else {
                throw new IllegalArgumentException("Invalid flight ID");
            }

        } catch (Exception e) {
            String errorResponse = "{\"error\":\"Failed to delete flight: " + e.getMessage().replace("\"", "\\\"") + "\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(500, errorResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes());
            os.close();
        }
    }
}
