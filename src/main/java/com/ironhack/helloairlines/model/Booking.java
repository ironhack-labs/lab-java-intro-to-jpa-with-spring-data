package com.ironhack.helloairlines.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table (name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull (message = "Customer ID cannot be empty")
    private int customerId;

    @NotNull (message = "Flight ID cannot be empty")
    private int flightId;

    //getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }


    //constructors
    public Booking(int customerId, int flightId){
        this.customerId = customerId;
        this.flightId = flightId;
    }

    public Booking(){}
}