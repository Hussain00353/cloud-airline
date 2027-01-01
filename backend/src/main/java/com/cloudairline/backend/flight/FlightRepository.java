package com.cloudairline.backend.flight;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, String> {

    List<Flight> findByOriginIgnoreCase(String origin);

    List<Flight> findByDestinationIgnoreCase(String destination);

    List<Flight> findByOriginIgnoreCaseAndDestinationIgnoreCase(String origin, String destination);
}