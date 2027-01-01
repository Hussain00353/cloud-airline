package com.cloudairline.backend.flight;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> search(String origin, String destination) {
        if (origin != null && destination != null) {
            return flightRepository.findByOriginIgnoreCaseAndDestinationIgnoreCase(origin, destination);
        }
        if (origin != null) {
            return flightRepository.findByOriginIgnoreCase(origin);
        }
        if (destination != null) {
            return flightRepository.findByDestinationIgnoreCase(destination);
        }
        return flightRepository.findAll();
    }

    public Optional<Flight> findByFlightNumber(String flightNumber) {
        if (flightNumber == null) {
            return Optional.empty();
        }
        return flightRepository.findById(flightNumber.toUpperCase());
    }

    
    public Optional<Flight> findByFlightNumberForBooking(String flightNumber) {
        if (flightNumber == null) {
            return Optional.empty();
        }
        return flightRepository.findWithLockByFlightNumber(flightNumber.toUpperCase());
    }
}