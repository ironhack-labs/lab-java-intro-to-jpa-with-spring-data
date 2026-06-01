package com.ironhack.lab.repository;

import com.ironhack.lab.model.Customer;
import com.ironhack.lab.model.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByStatus(CustomerStatus status);

    List<Customer> findByTotalMilesFlownGreaterThan(Integer totalMilesFlown);
}
