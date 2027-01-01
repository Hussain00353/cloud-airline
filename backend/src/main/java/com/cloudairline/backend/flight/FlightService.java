package com.cloudairline.backend.flight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class FlightService {

    private final List<Flight> flights = List.of(
            new Flight("CA101", "Dublin", "Madrid", new BigDecimal("79.99"), 42),
            new Flight("CA202", "Dublin", "Paris", new BigDecimal("65.50"), 0),
            new Flight("CA303", "Dublin", "Rome", new BigDecimal("99.00"), 7),
            new Flight("CA404", "Dublin", "Berlin", new BigDecimal("55.00"), 12));

    public List<Flight> search(String origin, String destination) {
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

    public Optional<Flight> findByFlightNumber(String flightNumber) {
        for (Flight flight : flights) {
            if (flight.flightNumber().equalsIgnoreCase(flightNumber)) {
                return Optional.of(flight);
            }
        }
        return Optional.empty();
    }
}