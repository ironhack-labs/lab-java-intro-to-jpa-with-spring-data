package com.workshop.week7.models;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    private Integer totalMilesFlow;

    protected Customer(){
    }

    public Customer(String name, CustomerStatus status, Integer totalMilesFlow){
        this.name = name;
        this.status = status;
        this.totalMilesFlow = totalMilesFlow;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }

    public Integer getTotalMilesFlow() {
        return totalMilesFlow;
    }

    public void setTotalMilesFlow(Integer totalMilesFlow) {
        this.totalMilesFlow = totalMilesFlow;
    }
}