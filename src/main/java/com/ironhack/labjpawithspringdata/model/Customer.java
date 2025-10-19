package com.ironhack.labjpawithspringdata.model;

import com.ironhack.labjpawithspringdata.enums.CustomerStatus;
import jakarta.persistence.*;

@Entity
@Table (name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @Column(name = "mileage")
    private int mileage;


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

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer() {
    }

    public Customer(String name, CustomerStatus status, int mileage) {
        this.name = name;
        this.status = status;
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status=" + status +
                ", mileage=" + mileage +
                '}';
    }
}
