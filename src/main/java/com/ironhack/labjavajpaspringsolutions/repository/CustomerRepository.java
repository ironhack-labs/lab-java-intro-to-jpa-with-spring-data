package com.ironhack.labjavajpaspringsolutions.repository;

import com.ironhack.labjavajpaspringsolutions.enums.CustomerStatus;
import com.ironhack.labjavajpaspringsolutions.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findCustomersByCustomerStatus(CustomerStatus customerStatus);
    List<Customer> findCustomersByTotalMileageFlownGreaterThan (int totalMileageFlown);


}
