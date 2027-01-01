package com.cloudairline.backend.flight;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    private String flightNumber;

    private String origin;
    private String destination;
    private BigDecimal price;
    private int seatsLeft;

    protected Flight() {
        // The database library needs an empty constructor
    }

    public Flight(String flightNumber, String origin, String destination, BigDecimal price, int seatsLeft) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.seatsLeft = seatsLeft;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getSeatsLeft() {
        return seatsLeft;
    }

    public void bookSeat() {
        seatsLeft = seatsLeft - 1;
    }
}