package com.example.airlinelab.model;

import com.example.airlinelab.enums.CustomerStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerStatus status;

    @Column(name = "total_miles_flown", nullable = false)
    private Integer totalMilesFlown;

    public Customer() {}

    public Customer(String name, CustomerStatus status, Integer totalMilesFlown) {
        this.name = name;
        this.status = status;
        this.totalMilesFlown = totalMilesFlown;
    }

    public Customer(String alice, CustomerStatus customerStatus, int totalMilesFlown) {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CustomerStatus getStatus() { return status; }
    public void setStatus(CustomerStatus status) { this.status = status; }
    public Integer getTotalMilesFlown() { return totalMilesFlown; }
    public void setTotalMilesFlown(Integer totalMilesFlown) { this.totalMilesFlown = totalMilesFlown; }
}