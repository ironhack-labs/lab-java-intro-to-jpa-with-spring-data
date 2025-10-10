package com.ironhack.flightsjpa.repository;

import com.ironhack.flightsjpa.enums.Status;
import com.ironhack.flightsjpa.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findCustomersByCustomerStatus(Status status);
    List<Customer> findByTotalCustomerMileageGreaterThan(int totalCustomerMileage);
}
