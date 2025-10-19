package com.ironhack.labjpawithspringdata.service;

import com.ironhack.labjpawithspringdata.enums.CustomerStatus;
import com.ironhack.labjpawithspringdata.model.Customer;
import com.ironhack.labjpawithspringdata.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    public Customer create(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> findByStatus(CustomerStatus status) {
        return customerRepository.findByStatus(status);
    }

    public List<Customer> findAllByMileageGreaterThan(int mileage) {
        return customerRepository.findAllByMileageGreaterThan(mileage);
    }
}
