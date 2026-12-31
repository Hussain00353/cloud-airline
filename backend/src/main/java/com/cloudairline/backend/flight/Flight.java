package com.cloudairline.backend.flight;

import java.math.BigDecimal;

public record Flight(
        String flightNumber,
        String origin,
        String destination,
        BigDecimal price,
        int seatsLeft) {
}