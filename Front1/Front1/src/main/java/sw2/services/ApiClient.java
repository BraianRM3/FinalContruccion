/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sw2.services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

/**
 *
 * @author brahy
 */
public class ApiClient {
     private static final String API_URL_BASE = "http://localhost:8080/api/codexApi"; 
    private final HttpClient client = HttpClient.newHttpClient();

    // DELETE sin body
    public CompletableFuture<Boolean> delete(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL_BASE + url))
                    .DELETE()
                    .build();

            return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(response -> {
                        int code = response.statusCode();
                        // 200-299 = OK
                        return code >= 200 && code < 300;
                    });

        } catch (Exception e) {
            throw new RuntimeException("Error creando request DELETE", e);
        }
    }
}

