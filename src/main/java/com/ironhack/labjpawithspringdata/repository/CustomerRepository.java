package com.ironhack.labjpawithspringdata.repository;

import com.ironhack.labjpawithspringdata.enums.CustomerStatus;
import com.ironhack.labjpawithspringdata.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer>findByStatus(CustomerStatus status);
    List<Customer>findAllByMileageGreaterThan(int mileage);

}
