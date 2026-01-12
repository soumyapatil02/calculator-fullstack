package com.example.calculator;

import com.example.calculator.service.CalculatorService;
import com.example.calculator.model.Operation;
import com.example.calculator.model.CalculationResult;
import com.example.calculator.exception.InvalidOperationException;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Calculator REST API Application
 */
public class Calculator {
    private static final Logger LOGGER = Logger.getLogger(Calculator.class.getName());
    private static final int PORT = 8080;
    private static final CalculatorService calculatorService = new CalculatorService();
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
            
            server.createContext("/api/calculate", new CalculateHandler());
            server.createContext("/api/health", new HealthCheckHandler());
            server.createContext("/", new RootHandler());
            
            server.setExecutor(null);
            server.start();
            
            LOGGER.info("Calculator API Server started on port " + PORT);
            System.out.println("Server running at http://localhost:" + PORT);
            System.out.println("Health check: http://localhost:" + PORT + "/api/health");
            System.out.println("Calculate: POST to http://localhost:" + PORT + "/api/calculate");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to start server", e);
            System.exit(1);
        }
    }

    static class CalculateHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Add CORS headers
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }
            
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }

            try {
                String requestBody = new String(exchange.getRequestBody().readAllBytes());
                Map<String, Object> request = gson.fromJson(requestBody, Map.class);
                
                double num1 = ((Number) request.get("num1")).doubleValue();
                double num2 = ((Number) request.get("num2")).doubleValue();
                String operation = (String) request.get("operation");
                
                CalculationResult result = calculatorService.calculate(num1, num2, Operation.valueOf(operation.toUpperCase()));
                
                String response = gson.toJson(result);
                sendResponse(exchange, 200, response);
                
                LOGGER.info(String.format("Calculation: %.2f %s %.2f = %.2f", num1, operation, num2, result.getResult()));
            } catch (InvalidOperationException e) {
                sendResponse(exchange, 400, "{\"error\":\"" + e.getMessage() + "\"}");
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error processing request", e);
                sendResponse(exchange, 400, "{\"error\":\"Invalid request format\"}");
            }
        }
    }

    static class HealthCheckHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            
            Map<String, Object> health = new HashMap<>();
            health.put("status", "UP");
            health.put("service", "Calculator API");
            health.put("version", "1.0.0");
            health.put("timestamp", System.currentTimeMillis());
            
            String response = gson.toJson(health);
            sendResponse(exchange, 200, response);
        }
    }

    static class RootHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html><html><head><title>Calculator API</title></head><body>" +
                    "<h1>Calculator REST API</h1>" +
                    "<p>Endpoints:</p><ul>" +
                    "<li>POST /api/calculate - Perform calculations</li>" +
                    "<li>GET /api/health - Health check</li></ul>" +
                    "<p>Example: POST {\"num1\": 10, \"num2\": 5, \"operation\": \"ADD\"}</p>" +
                    "</body></html>";
            
            exchange.getResponseHeaders().add("Content-Type", "text/html");
            sendResponse(exchange, 200, html);
        }
    }

    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}