package com.ironhack.lab7.Repository;

import com.ironhack.lab7.Enum.CustomerStatus;
import com.ironhack.lab7.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findByStatus(CustomerStatus status);
    List<Customer> TotalMilesGreaterThan(Integer miles);
}
