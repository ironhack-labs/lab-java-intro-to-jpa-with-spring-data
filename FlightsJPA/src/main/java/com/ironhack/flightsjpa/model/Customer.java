package com.ironhack.flightsjpa.model;
import com.ironhack.flightsjpa.enums.Status;

import jakarta.persistence.*;

@Entity
@Table
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;

    @Column(length = 100, nullable = false)
    private String customer_name;

    @Enumerated(EnumType.STRING)
    private Status customerStatus;
    private int totalCustomerMileage;

    public Customer() {

    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public Status getCustomerStatus() {
        return customerStatus;
    }

    public void setCustomerStatus(Status customerStatus) {
        this.customerStatus = customerStatus;
    }

    public int getTotalCustomerMileage() {
        return totalCustomerMileage;
    }

    public void setTotalCustomerMileage(int totalCustomerMileage) {
        this.totalCustomerMileage = totalCustomerMileage;
    }

    public Customer(String customer_name, Status customerStatus, int totalCustomerMileage) {
        this.customer_name = customer_name;
        this.customerStatus = customerStatus;
        this.totalCustomerMileage = totalCustomerMileage;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", customer_name='" + customer_name + '\'' +
                ", customer_status=" + customerStatus +
                ", total_customer_mileage=" + totalCustomerMileage +
                '}';
    }
}

