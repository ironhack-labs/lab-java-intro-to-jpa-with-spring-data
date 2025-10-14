package com.ironhack.labjavaintrotojpawithspringjpasolutions.model;

import com.ironhack.labjavaintrotojpawithspringjpasolutions.Enum.Status;
import jakarta.persistence.*;
@Entity
@Table(name = "customer")

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long customerId;
    @Column(name = "CustomerName", nullable = false,length = 200)
    private String CustomerName;
    @Enumerated(EnumType.STRING)
    private Status status;
    private int totalCustomerMileage;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }


    public String getName() {
        return CustomerName;
    }

    public void setName(String name) {
        this.CustomerName = name;
    }

    public int getTotalCustomerMileage() {
        return totalCustomerMileage;
    }

    public void setTotalCustomerMileage(int totalCustomerMileage) {
        this.totalCustomerMileage = totalCustomerMileage;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Customer(String customerName, Status status, int totalCustomerMileage) {
        CustomerName = customerName;
        this.status = status;
        this.totalCustomerMileage = totalCustomerMileage;
    }

    public Customer() {
    }
}
