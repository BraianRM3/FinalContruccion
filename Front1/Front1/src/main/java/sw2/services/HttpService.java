/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sw2.services;
/*
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import jdk.jshell.SourceCodeAnalysis;*/

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author brahy
 */
public class HttpService {

    private final HttpClient client;
    private final ObjectMapper mapper;
    private final String API_URL_BASE = "http://localhost:8080/api/codexApi";

    public HttpService() {
        client = HttpClient.newHttpClient();
        mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public <T> CompletableFuture<T> get(String url, Class<T> responseType) {
        return get(url, new TypeReference<T>() {
            @Override
            public Type getType() {
                return responseType;
            }
        });
    }

    public <T> CompletableFuture<T> get(String url, TypeReference<T> responseType) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL_BASE + url))
                .GET()
                .build();
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    String responseBody = response.body();
                    try {
                        return mapper.readValue(responseBody, responseType);
                    } catch (Exception e) {
                        throw new RuntimeException("Error Parseando Respuestas", e);
                    }
                });

    }

    public <T> CompletableFuture<T> post(String url, Object requestBody, Class<T> responseType) {
        try {
            String jsonBody = mapper.writeValueAsString(requestBody);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL_BASE + url))
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .header("Content-Type", "application/json") 
                    .build();

            return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(response -> {
                        String responseBody = response.body();
                        try {
                            return mapper.readValue(responseBody, responseType);
                        } catch (Exception e) {
                            throw new RuntimeException("Error Parseando Respuestas", e);
                        }
                    });

        } catch (Exception e) {
            throw new RuntimeException("Error Creando Request POST", e);
        }
    }

    public <T> CompletableFuture<T> put(String url, Object requestBody, Class<T> responseType) {
        try {
            String jsonBody = mapper.writeValueAsString(requestBody);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL_BASE + url))
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .header("Content-Type", "application/json") 
                    .build();

            return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(response -> {
                        String responseBody = response.body();
                        try {
                            return mapper.readValue(responseBody, responseType);
                        } catch (Exception e) {
                            throw new RuntimeException("Error Parseando Respuestas", e);
                        }
                    });

        } catch (Exception e) {
            throw new RuntimeException("Error Creando Request PUT", e);
        }
    }

    public CompletableFuture<Boolean> delete(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL_BASE + url))
                    .DELETE()
                    .build();

            return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(response ->
                            response.statusCode() >= 200 && response.statusCode() < 300
                    );

        } catch (Exception e) {
            throw new RuntimeException("Error Creando Request DELETE", e);
        }
    }
    }

