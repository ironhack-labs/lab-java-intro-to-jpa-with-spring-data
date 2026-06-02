package com.workshop.week7.repositories;

import com.workshop.week7.models.Customer;
import com.workshop.week7.models.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findByStatus(CustomerStatus status);
}