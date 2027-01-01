package com.cloudairline.backend.booking;

public record BookingRequest(
        String flightNumber,
        String passengerName,
        String email) {
}