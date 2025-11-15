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

public class DashboardController implements HttpHandler {

    public DashboardController() {
        // No dependencies needed - we'll query the database directly
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        
        if ("GET".equals(method)) {
            handleGetDashboard(exchange);
        } else {
            // Method not allowed
            exchange.sendResponseHeaders(405, -1);
        }
    }

    private void handleGetDashboard(HttpExchange exchange) throws IOException {
        try {
            // Query database directly for counts
            int totalAirlines = getTableCount("airlines");
            int totalFlights = getTableCount("flights");
            int totalPassengers = getTableCount("passengers");
            int totalBookings = getTableCount("bookings");

            String jsonResponse = String.format(
                "{\"totalAirlines\":%d,\"totalFlights\":%d,\"totalPassengers\":%d,\"totalBookings\":%d}",
                totalAirlines, totalFlights, totalPassengers, totalBookings
            );

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(jsonResponse.getBytes());
            os.close();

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

    private int getTableCount(String tableName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + tableName;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        }
    }
}
