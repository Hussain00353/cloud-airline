package com.cloudairline.backend.flight;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;

public interface FlightRepository extends JpaRepository<Flight, String> {

    List<Flight> findByOriginIgnoreCase(String origin);

    List<Flight> findByDestinationIgnoreCase(String destination);

    List<Flight> findByOriginIgnoreCaseAndDestinationIgnoreCase(String origin, String destination);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Flight> findWithLockByFlightNumber(String flightNumber);
}