package com.example.labjpa.entity;

import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;
    private int totalMiles;

    public Customer() {}
    public Customer(String name, CustomerStatus status, int totalMiles) {
        this.name = name;
        this.status = status;
        this.totalMiles = totalMiles;
    }
}
