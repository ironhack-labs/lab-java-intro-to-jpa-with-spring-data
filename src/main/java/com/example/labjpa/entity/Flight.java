package com.example.labjpa.entity;

import jakarta.persistence.*;

@Entity
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String flightNumber;
    private String aircraft;
    private int totalSeats;
    private int distance;

    public Flight() {}
    public Flight(String flightNumber, String aircraft, int totalSeats, int distance) {
        this.flightNumber = flightNumber;
        this.aircraft = aircraft;
        this.totalSeats = totalSeats;
        this.distance = distance;
    }
}
