package com.week7.WK7task.Repositories;

import com.week7.WK7task.Model.Customer;
import com.week7.WK7task.Model.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByStatus(CustomerStatus status);

    List<Customer> findByTotalCustomerMileageGreaterThan(Integer mileage);

}
