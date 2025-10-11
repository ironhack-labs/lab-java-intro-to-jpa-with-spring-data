package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String flightNumber;
    private String aircraft;
    private Integer totalSeats;
    private Integer mileage;

    public Flight() {}

    public Flight(String FlightNumber, String aircraft, Integer totalSeats, Integer mileage) {
        this.flightNumber = flightNumber;
        this.aircraft = aircraft;
        this.totalSeats = totalSeats;
        this.mileage = mileage;
    }

    public Long getId() { return id; }

    public String getFlightNumber() { return flightNumber; }

    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getAircraft() { return aircraft; }

    public void setAircraft(String aircraft) { this.aircraft = aircraft; }

    public Integer getTotalSeats() { return totalSeats; }

    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }

    public Integer getMileage() { return mileage; }

    public void setMileage(Integer mileage) { this.mileage = mileage; }
}
