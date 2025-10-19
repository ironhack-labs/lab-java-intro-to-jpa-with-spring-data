package com.ironhack.labjpawithspringdata.model;

import jakarta.persistence.*;

@Entity
@Table (name = "flight")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "flight_number", nullable = false, length = 50)
    private String flightNumber;

    @Column (name = "aircraft",  nullable = false, length = 50)
    private String aircraft;

    @Column (name = "total_seats")
    private int totalNumberOfSeats;

    private int mileage;

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAircraft() {
        return aircraft;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public int getTotalNumberOfSeats() {
        return totalNumberOfSeats;
    }

    public void setTotalNumberOfSeats(int totalNumberOfSeats) {
        this.totalNumberOfSeats = totalNumberOfSeats;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Flight() {
    }

    public Flight(String flightNumber, String aircraft, int totalNumberOfSeats, int mileage) {
        this.flightNumber = flightNumber;
        this.aircraft = aircraft;
        this.totalNumberOfSeats = totalNumberOfSeats;
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "id=" + id +
                ", flightNumber='" + flightNumber + '\'' +
                ", aircraft='" + aircraft + '\'' +
                ", totalNumberOfSeats=" + totalNumberOfSeats +
                ", mileage=" + mileage +
                '}';
    }
}
