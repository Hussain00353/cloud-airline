package com.cloudairline.backend.flight;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class FlightDataLoader implements CommandLineRunner {

    private final FlightRepository flightRepository;

    public FlightDataLoader(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public void run(String... args) {
        if (flightRepository.count() == 0) {
            flightRepository.saveAll(List.of(
                    new Flight("CA101", "Dublin", "Madrid", new BigDecimal("79.99"), 42),
                    new Flight("CA202", "Dublin", "Paris", new BigDecimal("65.50"), 0),
                    new Flight("CA303", "Dublin", "Rome", new BigDecimal("99.00"), 7),
                    new Flight("CA404", "Dublin", "Berlin", new BigDecimal("55.00"), 12)));
            System.out.println("Added 4 sample flights to the database");
        }
    }
}