package com.cloudairline.backend.booking;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cloudairline.backend.flight.Flight;
import com.cloudairline.backend.flight.FlightService;

@Service
public class BookingService {

    private final FlightService flightService;
    private final List<Booking> bookings = new ArrayList<>();
    private int nextNumber = 1001;

    public BookingService(FlightService flightService) {
        this.flightService = flightService;
    }

    public Booking createBooking(BookingRequest request) {
        Optional<Flight> flight = flightService.findByFlightNumber(request.flightNumber());

        if (flight.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found");
        }
        if (flight.get().getSeatsLeft() == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Flight is sold out");
        }

        String reference = "BK" + nextNumber;
        nextNumber++;

        Booking booking = new Booking(
                reference,
                flight.get().getFlightNumber(),
                request.passengerName(),
                request.email());

        bookings.add(booking);
        return booking;
    }

    public Optional<Booking> findByReference(String reference) {
        for (Booking booking : bookings) {
            if (booking.reference().equalsIgnoreCase(reference)) {
                return Optional.of(booking);
            }
        }
        return Optional.empty();
    }
}