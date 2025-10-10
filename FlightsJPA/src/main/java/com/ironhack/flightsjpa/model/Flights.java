package com.ironhack.flightsjpa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "flights")
public class Flights {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int flight_id;

    @Column(length = 10, nullable = false)
    private String flight_number;
    @Column(length = 20, nullable = false, unique = true)
    private String aircraft_id;

    @Column(nullable = false)
    private int total_seats;

    @Column(nullable = false)
    private int flight_mileage;

    // empty constructor so JPA does not lose its shit
    public Flights() {

    }
// Getters and Setters
    public int getFlight_id() {
        return flight_id;
    }

    public void setFlight_id(int flight_id) {
        this.flight_id = flight_id;
    }

    public String getFlight_number() {
        return flight_number;
    }

    public void setFlight_number(String flight_number) {
        this.flight_number = flight_number;
    }

    public String getAircraft_id() {
        return aircraft_id;
    }

    public void setAircraft_id(String aircraft_id) {
        this.aircraft_id = aircraft_id;
    }

    public int getTotal_seats() {
        return total_seats;
    }

    public void setTotal_seats(int total_seats) {
        this.total_seats = total_seats;
    }

    public int getFlight_mileage() {
        return flight_mileage;
    }

    public void setFlight_mileage(int flight_mileage) {
        this.flight_mileage = flight_mileage;
    }

    public Flights(String flight_number, String aircraft_id, int total_seats, int flight_mileage) {
        this.flight_number = flight_number;
        this.aircraft_id = aircraft_id;
        this.total_seats = total_seats;
        this.flight_mileage = flight_mileage;
    }

    @Override
    public String toString() {
        return "Flights{" +
                "flight_id=" + flight_id +
                ", flight_number='" + flight_number + '\'' +
                ", aircraft_id=" + aircraft_id +
                ", total_seats=" + total_seats +
                ", flight_mileage=" + flight_mileage +
                '}';
    }
}
