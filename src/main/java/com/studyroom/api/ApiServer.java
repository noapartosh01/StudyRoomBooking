package com.studyroom.api;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.studyroom.models.User;
import com.studyroom.services.AuthService;
import com.studyroom.services.SessionManager;
import com.studyroom.storage.DataStorage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;

public class ApiServer {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static void main(String[] args) throws IOException {

        DataStorage storage = new DataStorage();

        List<User> users = storage.load(
                "data/users.json", User.class);

        AuthService authService = new AuthService(users);
        SessionManager sessionManager = new SessionManager();

        HttpServer server = HttpServer.create(
                new InetSocketAddress("localhost", 8080), 0);

        server.createContext("/api/health", exchange -> {
            sendResponse(exchange, 200,
                    "{\"status\":\"OK\"}");
        });

        server.createContext("/api/login", exchange -> {

            if (!exchange.getRequestMethod().equals("POST")) {
                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed\"}");
                return;
            }

            LoginRequest request;

            try {
                request = mapper.readValue(
                        exchange.getRequestBody(),
                        LoginRequest.class);
            } catch (IOException e) {
                sendResponse(exchange, 400,
                        "{\"error\":\"Invalid request\"}");
                return;
            }

            if (request == null) {
                sendResponse(exchange, 400,
                        "{\"error\":\"Invalid request\"}");
                return;
            }

            User user = authService.login(
                    request.id(), request.email());

            if (user == null) {
                sendResponse(exchange, 401,
                        "{\"error\":\"Invalid credentials\"}");
                return;
            }

            String token = sessionManager.createSession(user);

            String response = mapper.writeValueAsString(
                    Map.of(
                            "token", token,
                            "firstName", user.getFirstName(),
                            "role", user.getRole().name()
                    )
            );

            sendResponse(exchange, 200, response);
        });

        server.createContext("/api/me", exchange -> {

            if (!exchange.getRequestMethod().equals("GET")) {
                sendResponse(exchange, 405,
                        "{\"error\":\"Method not allowed\"}");
                return;
            }

            String authorization = exchange.getRequestHeaders()
                    .getFirst("Authorization");

            if (authorization == null ||
                    !authorization.startsWith("Bearer ")) {
                sendResponse(exchange, 401,
                        "{\"error\":\"Unauthorized\"}");
                return;
            }

            String token = authorization.substring(7);

            User user = sessionManager.getUser(token);

            if (user == null) {
                sendResponse(exchange, 401,
                        "{\"error\":\"Invalid token\"}");
                return;
            }

            String response = mapper.writeValueAsString(
                    Map.of(
                            "id", user.getId(),
                            "firstName", user.getFirstName(),
                            "lastName", user.getLastName(),
                            "role", user.getRole().name()
                    )
            );

            sendResponse(exchange, 200, response);
        });

        server.setExecutor(Executors.newFixedThreadPool(8));
        server.start();

        System.out.println(
                "Server running at http://localhost:8080");
    }

    public record LoginRequest(String id, String email) {
    }

    public static void sendResponse(
            HttpExchange exchange,
            int statusCode,
            String response) throws IOException {

        byte[] bytes = response.getBytes(
                StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type",
                "application/json; charset=UTF-8");

        exchange.sendResponseHeaders(
                statusCode, bytes.length);

        try (var output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}