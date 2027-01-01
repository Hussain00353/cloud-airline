package com.cloudairline.backend.flight;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping("/api/flights")
    public List<Flight> getFlights(
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String destination) {
        return flightService.search(origin, destination);
    }

    @GetMapping("/api/flights/{flightNumber}")
    public ResponseEntity<Flight> getFlight(@PathVariable String flightNumber) {
        Optional<Flight> flight = flightService.findByFlightNumber(flightNumber);

        if (flight.isPresent()) {
            return ResponseEntity.ok(flight.get());
        }
        return ResponseEntity.notFound().build();
    }
}