package com.cloudairline.backend.booking;

public record Booking(
        String reference,
        String flightNumber,
        String passengerName,
        String email) {
}