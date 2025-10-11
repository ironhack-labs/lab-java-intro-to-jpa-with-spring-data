package com.example.demo.model;

import jakarta.persistence.*;


@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    private Integer totalMilesFlown;

    public Customer() {}

    public Customer(String name, CustomerStatus status, Integer totalMilesFlown) {
        this.name = name;
        this.status = status;
        this.totalMilesFlown = totalMilesFlown;
}

public Long getId() { return id; }

public String getName() { return name; }

public void setName(String name) { this.name = name; }

public CustomerStatus getStatus() { return status; }

public void setStatus(CustomerStatus status) { this.status = status; }

public Integer getTotalMilesFlown() { return totalMilesFlown; }

public void setTotalMilesFlown(Integer totalMilesFlown) { this.totalMilesFlown = totalMilesFlown; }
}