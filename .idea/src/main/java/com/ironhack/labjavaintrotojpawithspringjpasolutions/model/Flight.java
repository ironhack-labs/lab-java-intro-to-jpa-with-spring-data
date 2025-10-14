package com.ironhack.labjavaintrotojpawithspringjpasolutions.model;

import jakarta.persistence.*;

@Entity
public class Flight {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long flightId;
    @Column(name = "flightNumber", nullable = false,length = 200)
    private String flightNumber;
    private int flightMileage;
    private String aircraftName;
    private int aircraftSeatNumber;

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public int getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(int flightMileage) {
        this.flightMileage = flightMileage;
    }

    public String getAircraftName() {
        return aircraftName;
    }

    public void setAircraftName(String aircraftName) {
        this.aircraftName = aircraftName;
    }

    public int getAircraftSeatNumber() {
        return aircraftSeatNumber;
    }

    public void setAircraftSeatNumber(int aircraftSeatNumber) {
        this.aircraftSeatNumber = aircraftSeatNumber;
    }

    public Flight(String flightNumber, int flightMileage, String aircraftName, int aircraftSeatNumber) {
        this.flightNumber = flightNumber;
        this.flightMileage = flightMileage;
        this.aircraftName = aircraftName;
        this.aircraftSeatNumber = aircraftSeatNumber;
    }

    public Flight() {
    }
}
