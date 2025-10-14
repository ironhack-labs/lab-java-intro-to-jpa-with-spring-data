package com.ironhack.labjavaintrotojpawithspringjpasolutions.model;

import jakarta.persistence.*;

@Entity
@Table(name = "aircraft")

public class Aircraft {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long aircraftId;
    @Column(name = "aircraftName", nullable = false,length = 200)
    private String aircraftName;
    private int aircraftSeatNumber;

    public Long getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(Long aircraftId) {
        this.aircraftId = aircraftId;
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

    public Aircraft(String aircraftName, int aircraftSeatNumber) {
        this.aircraftName = aircraftName;
        this.aircraftSeatNumber = aircraftSeatNumber;
    }

    public Aircraft() {
    }
}
