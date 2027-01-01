package com.cloudairline.backend.booking;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.cloudairline.backend.flight.Flight;
import com.cloudairline.backend.flight.FlightService;

@Service
public class BookingService {

    private final FlightService flightService;
    private final BookingRepository bookingRepository;

    public BookingService(FlightService flightService, BookingRepository bookingRepository) {
        this.flightService = flightService;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking createBooking(BookingRequest request) {
        Optional<Flight> flight = flightService.findByFlightNumberForBooking(request.flightNumber());

        if (flight.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found");
        }
        if (flight.get().getSeatsLeft() == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Flight is sold out");
        }

        flight.get().bookSeat();

        Booking booking = new Booking(
                newReference(),
                flight.get().getFlightNumber(),
                request.passengerName(),
                request.email());

        return bookingRepository.save(booking);
    }

    public Optional<Booking> findByReference(String reference) {
        return bookingRepository.findByReference(reference.toUpperCase());
    }

    private String newReference() {
        return UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}