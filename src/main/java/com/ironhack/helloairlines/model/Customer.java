package com.ironhack.helloairlines.model;


import com.ironhack.helloairlines.enums.CustomerStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "customers")
public class Customer{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    //not blank only works on strings, not null on other types of variables/fields
    @NotNull(message = "Status cannot be blank")
    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @PositiveOrZero (message = "Mileage cannot be negative")
    private int customerMileage;


    //getters and setters
    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId){
        this.customerId = customerId;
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

    public int getCustomerMileage() {
        return customerMileage;
    }

    public void setCustomerMileage(int customerMileage) {
        this.customerMileage = customerMileage;
    }


    //constructors
    public Customer(String name, CustomerStatus status, int totalMileage){
        this.name = name;
        this.status = status;
        this.customerMileage = totalMileage;
    }

    public Customer(){}
}