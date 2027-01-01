package com.cloudairline.backend.flight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

    private final List<Flight> flights = List.of(
            new Flight("CA101", "Dublin", "Madrid", new BigDecimal("79.99"), 42),
            new Flight("CA202", "Dublin", "Paris", new BigDecimal("65.50"), 0),
            new Flight("CA303", "Dublin", "Rome", new BigDecimal("99.00"), 7),
            new Flight("CA404", "Dublin", "Berlin", new BigDecimal("55.00"), 12));

    @GetMapping("/api/flights")
    public List<Flight> getFlights(
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String destination) {

        List<Flight> results = new ArrayList<>();

        for (Flight flight : flights) {
            boolean originMatches = origin == null || flight.origin().equalsIgnoreCase(origin);
            boolean destinationMatches = destination == null || flight.destination().equalsIgnoreCase(destination);

            if (originMatches && destinationMatches) {
                results.add(flight);
            }
        }
        return results;
    }

    @GetMapping("/api/flights/{flightNumber}")
    public ResponseEntity<Flight> getFlight(@PathVariable String flightNumber) {
        for (Flight flight : flights) {
            if (flight.flightNumber().equalsIgnoreCase(flightNumber)) {
                return ResponseEntity.ok(flight);
            }
        }
        return ResponseEntity.notFound().build();
    }
}