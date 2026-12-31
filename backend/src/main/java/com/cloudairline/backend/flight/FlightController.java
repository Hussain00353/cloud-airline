package com.cloudairline.backend.flight;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

    private final List<Flight> flights = List.of(
            new Flight("CA101", "Dublin", "Madrid", new BigDecimal("79.99"), 42),
            new Flight("CA202", "Dublin", "Paris", new BigDecimal("65.50"), 0),
            new Flight("CA303", "Dublin", "Rome", new BigDecimal("99.00"), 7));

    @GetMapping("/api/flights")
    public List<Flight> getAllFlights() {
        return flights;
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