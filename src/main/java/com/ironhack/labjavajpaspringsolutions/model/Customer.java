package com.ironhack.labjavajpaspringsolutions.model;

import com.ironhack.labjavajpaspringsolutions.enums.CustomerStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private int id;

    @Column(name="customer_name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name="customer_status")
    private CustomerStatus customerStatus;

    @Column(name="total_mileage_flown")
    private int totalMileageFlown;

    public Customer(){
    }



    public Customer(String name, CustomerStatus customerStatus, int totalMileageFlown) {
        this.name = name;
        this.customerStatus = customerStatus;
        this.totalMileageFlown = totalMileageFlown;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CustomerStatus getCustomerStatus() {
        return customerStatus;
    }

    public void setCustomerStatus(CustomerStatus customerStatus) {
        this.customerStatus = customerStatus;
    }

    public int getTotalMileageFlown() {
        return totalMileageFlown;
    }

    public void setTotalMileageFlown(int totalMileageFlown) {
        this.totalMileageFlown = totalMileageFlown;
    }
}