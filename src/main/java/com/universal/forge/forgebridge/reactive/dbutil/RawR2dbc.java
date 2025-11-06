/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.reactive.dbutil;

/**
 *
 * @author bolaj
 */
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.Result;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class RawR2dbc{

    
    /***
    public static void main(String[] args) throws InterruptedException {
        // 1. Define the R2DBC Connection URL (H2 in-memory in this case)
        String url = "r2dbc:h2:mem:///testdb";
        ConnectionFactory connectionFactory = ConnectionFactories.get(url);

        // 2. Execute the entire logic sequence
        initializeDatabase(connectionFactory) // Create table and insert data
            .thenMany(queryData(connectionFactory)) // Query and print data
            .doOnNext(System.out::println)
            .blockLast(); // Blocking to keep the main thread alive for the demo

        System.out.println("Execution finished.");
    }

    // --- Database Initialization (Create Table and Insert Data) ---
    private static Mono<Void> initializeDatabase(ConnectionFactory factory) {
        String createTable = "CREATE TABLE IF NOT EXISTS item (id INT PRIMARY KEY, name VARCHAR(100))";
        String insertData = "INSERT INTO item (id, name) VALUES (1, 'Non-blocking Widget')";

        return Mono.from(factory.create()) // Get a non-blocking Connection
            .flatMap(conn -> {
                // Execute CREATE TABLE
                Mono<Void> create = Mono.from(conn.createStatement(createTable).execute())
                    .flatMap(Result::getRowsUpdated)
                    .then();

                // Execute INSERT
                Mono<Void> insert = Mono.from(conn.createStatement(insertData).execute())
                    .flatMap(Result::getRowsUpdated)
                    .then();

                // Run them sequentially and then close the connection
                return create.then(insert).doFinally(signalType -> conn.close());
            });
    }

    // --- Data Query ---
    private static Flux<String> queryData(ConnectionFactory factory) {
        String selectData = "SELECT id, name FROM item";

        return Mono.from(factory.create()) // Get a non-blocking Connection
            .flatMapMany(conn -> {
                Flux<String> results = Flux.from(conn.createStatement(selectData).execute())
                    .flatMap(result -> result.map((row, rowMetadata) -> 
                        "ID: " + row.get("id", Integer.class) + ", Name: " + row.get("name", String.class)
                    ))
                    // Close the connection once the Flux is completed or cancelled
                    .doFinally(signalType -> conn.close());
                
                return results;
            });
    }
    
    ***/
    
    
}
