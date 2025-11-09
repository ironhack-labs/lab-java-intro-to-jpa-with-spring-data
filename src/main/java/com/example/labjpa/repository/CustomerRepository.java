package com.example.labjpa.repository;

import com.example.labjpa.entity.Customer;
import com.example.labjpa.entity.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByStatus(CustomerStatus status);
    List<Customer> findByTotalMilesGreaterThan(int miles);
}
