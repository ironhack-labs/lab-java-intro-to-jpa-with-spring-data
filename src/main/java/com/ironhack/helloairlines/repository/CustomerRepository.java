package com.ironhack.helloairlines.repository;

import com.ironhack.helloairlines.enums.CustomerStatus;
import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Customer findCustomerByCustomerId(Long customerId);

    //find customers by status
    List<Customer> findCustomerByStatus(CustomerStatus status);

    //find customers with mileage over 100,000
    List<Customer> findCustomersByCustomerMileageGreaterThan(int mileage);
}
