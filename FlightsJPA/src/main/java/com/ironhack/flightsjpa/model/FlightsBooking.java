package com.ironhack.flightsjpa.model;

import jakarta.persistence.*;

@Entity
public class FlightsBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private int bookingId;

    @Column(name= "customer_id", nullable = false)
    private int customerId;

    @Column(name = "flight_id",nullable = false)
    private int flightId;

    public FlightsBooking() {

    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int booking_id) {
        this.bookingId = booking_id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customer_id) {
        this.customerId = customer_id;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flight_id) {
        this.flightId = flight_id;
    }

    public FlightsBooking(int customerId, int flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

    @Override
    public String toString() {
        return "FlightsBooking{" +
                "booking_id=" + bookingId +
                ", customer_id=" + customerId +
                ", flight_id=" + flightId +
                '}';
    }
}
