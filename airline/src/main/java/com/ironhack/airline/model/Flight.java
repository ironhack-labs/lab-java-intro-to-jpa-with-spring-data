package com.ironhack.airline.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
    private Integer id;

    @Column(name = "flight_number", unique = true)
    private String flightNumber;

    @Column(name = "aircraft_type")
    private String aircraft;

    @Column(name = "total_seats")
    private Integer totalSeats;

    @Column(name = "flight_mileage")
    private Integer mileage;

    //Constructor for use CommandLineRunner.
    public Flight(String flightNumber, String aircraft, Integer totalSeats, Integer mileage) {
        this.flightNumber = flightNumber;
        this.aircraft = aircraft;
        this.totalSeats = totalSeats;
        this.mileage = mileage;
    }
}
