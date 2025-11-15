package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.Airline;
import service.AirlineService;
import util.JsonUtil;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class AirlineController implements HttpHandler {
    private final AirlineService airlineService;

    public AirlineController(AirlineService airlineService) {
        this.airlineService = airlineService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // Add CORS headers
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        try {
            switch (method) {
                case "OPTIONS":
                    handleOptions(exchange);
                    break;
                case "GET":
                    if (path.equals("/api/airlines")) {
                        handleGetAllAirlines(exchange);
                    } else if (path.startsWith("/api/airlines/")) {
                        String idStr = path.substring("/api/airlines/".length());
                        int id = Integer.parseInt(idStr);
                        handleGetAirlineById(exchange, id);
                    }
                    break;
                case "POST":
                    if (path.equals("/api/airlines")) {
                        handleCreateAirline(exchange);
                    }
                    break;
                case "DELETE":
                    if (path.startsWith("/api/airlines/")) {
                        String idStr = path.substring("/api/airlines/".length());
                        int id = Integer.parseInt(idStr);
                        handleDeleteAirline(exchange, id);
                    }
                    break;
                default:
                    sendResponse(exchange, 405, "Method Not Allowed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            sendResponse(exchange, 500, "Internal Server Error: " + e.getMessage());
        }
    }

    private void handleOptions(HttpExchange exchange) throws IOException {
        exchange.sendResponseHeaders(200, 0);
        exchange.close();
    }

    private void handleGetAllAirlines(HttpExchange exchange) throws IOException {
        List<Airline> airlines = airlineService.getAirlines();
        String jsonResponse = JsonUtil.toJson(airlines);
        sendJsonResponse(exchange, 200, jsonResponse);
    }

    private void handleGetAirlineById(HttpExchange exchange, int id) throws IOException {
        Airline airline = airlineService.getAirlineById(id);
        if (airline != null) {
            String jsonResponse = JsonUtil.toJson(airline);
            sendJsonResponse(exchange, 200, jsonResponse);
        } else {
            sendResponse(exchange, 404, "Airline not found");
        }
    }

    private void handleCreateAirline(HttpExchange exchange) throws IOException {
        String requestBody = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        
        try {
            // Parse JSON manually (simple parsing for name field)
            String name = extractJsonField(requestBody, "name");
            String code = extractJsonField(requestBody, "code");
            
            if (name == null || name.trim().isEmpty()) {
                sendResponse(exchange, 400, "Airline name is required");
                return;
            }

            // Create new airline with enhanced constructor
            Airline airline = new Airline(name.trim(), code != null ? code.trim() : "");
            airlineService.addAirline(airline);
            
            String jsonResponse = JsonUtil.toJson(airline);
            sendJsonResponse(exchange, 201, jsonResponse);
        } catch (Exception e) {
            sendResponse(exchange, 400, "Invalid JSON format");
        }
    }

    private void handleDeleteAirline(HttpExchange exchange, int id) throws IOException {
        boolean deleted = airlineService.deleteAirline(id);
        if (deleted) {
            sendResponse(exchange, 200, "Airline deleted successfully");
        } else {
            sendResponse(exchange, 404, "Airline not found");
        }
    }

    private String extractJsonField(String json, String fieldName) {
        String pattern = "\"" + fieldName + "\"\\s*:\\s*\"([^\"]+)\"";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        return m.find() ? m.group(1) : null;
    }

    private void sendJsonResponse(HttpExchange exchange, int statusCode, String jsonResponse) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] response = jsonResponse.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, response.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response);
        }
    }

    private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, responseBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBytes);
        }
    }
}
