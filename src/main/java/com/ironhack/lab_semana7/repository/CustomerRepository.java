package com.ironhack.lab_semana7.repository;

import com.ironhack.lab_semana7.enums.CustomerStatus;
import com.ironhack.lab_semana7.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByStatus(CustomerStatus status);
}
