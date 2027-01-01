package com.cloudairline.backend.booking;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String reference;

    private String flightNumber;
    private String passengerName;
    private String email;

    protected Booking() {
        // The database library needs an empty constructor
    }

    public Booking(String reference, String flightNumber, String passengerName, String email) {
        this.reference = reference;
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.email = email;
    }

    public String getReference() {
        return reference;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getEmail() {
        return email;
    }
}