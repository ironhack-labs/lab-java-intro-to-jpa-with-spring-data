package com.ironhack.helloairlines.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


@Entity
@Table (name = "flights")
public class Flight{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightId;

    @NotBlank(message = "Aircraft type cannot be blank")
    private String aircraft;

    @Positive (message = "Seats number must be bigger than 0")
    private int seatsNo;

    @PositiveOrZero (message = "Flight mileage cannot be negative")
    private int flightMileage;


    //getters and setters
    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public String getAircraft() {
        return aircraft;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public int getSeatsNo() {
        return seatsNo;
    }

    public void setSeatsNo(int seatsNo) {
        this.seatsNo = seatsNo;
    }

    public int getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(int flightMileage) {
        this.flightMileage = flightMileage;
    }


    //constructors
    public Flight(String aircraft, int seatsNo, int flightMileage) {
        this.aircraft = aircraft;
        this.seatsNo = seatsNo;
        this.flightMileage = flightMileage;
    }

    public Flight(){}
}