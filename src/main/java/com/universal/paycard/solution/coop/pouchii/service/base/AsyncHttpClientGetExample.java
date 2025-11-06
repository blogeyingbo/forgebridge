/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.service.base;

/**
 *
 * @author bolaj
 */
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AsyncHttpClientGetExample {
    
     private static final Logger logger = LoggerFactory.getLogger(AsyncHttpClientGetExample.class);

     
     
    public static void main(String[] args) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos/1"))
                .GET() // or .build() since GET is the default
                .build();

        logger.info("Starting remote call");
        // 1. Send the request asynchronously
        CompletableFuture<HttpResponse<String>> futureResponse = 
            client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

        // 2. Attach a callback to handle the response when it arrives
        futureResponse.thenAccept(response -> {
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Response Body:\n" + response.body());
        }).exceptionally(ex -> {
            // 3. Handle any exceptions that occurred
            logger.info("HTTP Request failed: " + ex.getMessage());
            System.err.println("HTTP Request failed: " + ex.getMessage());
            return null; // Return null to complete the exceptionally stage
        });

        // This line executes immediately, demonstrating non-blocking nature
        logger.info("Request sent. Continuing execution...");
        System.out.println("Request sent. Continuing execution...");

        // Keep the main thread alive until the CompletableFuture completes
        try {
            futureResponse.join(); // Blocks until the future is done (for example purposes)
        } catch (Exception e) {
            logger.info("Remote call could note be completed");
            // Handled in exceptionally, but join() can throw exceptions too
        }
    }
    
    
    
    
}