package com.ironhack.airline.model;

import com.ironhack.airline.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Integer id;

    @Column(name = "customer_name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_status")
    private CustomerStatus status;

    @Column(name = "total_miles_flown")
    private Integer totalMilesFlown;

    //Constructor for use CommandLineRunner.
    public Customer(String name, CustomerStatus status, Integer totalMilesFlown) {
        this.name = name;
        this.status = status;
        this.totalMilesFlown = totalMilesFlown;
    }
}
