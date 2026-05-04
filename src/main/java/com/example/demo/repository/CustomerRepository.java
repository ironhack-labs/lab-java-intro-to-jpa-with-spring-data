package com.example.demo.repository;

import com.example.demo.enums.CustomerStatus;
import com.example.demo.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByName(String name);
    List<Customer> findByStatus(CustomerStatus status);
    List<Customer> findByTotalMileageGreaterThan(int mileage);
}
