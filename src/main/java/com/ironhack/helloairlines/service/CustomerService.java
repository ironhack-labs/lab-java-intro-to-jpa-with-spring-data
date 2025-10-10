package com.ironhack.helloairlines.service;

import com.ironhack.helloairlines.enums.CustomerStatus;
import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.model.Customer;
import com.ironhack.helloairlines.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    //CRUD
    //read all
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    //read by id
    public Customer getCustomerByCustomerId(Long id){
        return customerRepository.findCustomerByCustomerId(id);
    }

    //create
    public Customer create(Customer customer){
        return customerRepository.save(customer);
    }

    //update
    public Customer update(Long customerId, Customer customer){
        Customer customerToUpdate = getCustomerByCustomerId(customerId);

        customerToUpdate.setName(customer.getName());
        customerToUpdate.setStatus(customer.getStatus());
        customerToUpdate.setCustomerMileage(customer.getCustomerMileage());

        return customerRepository.save(customerToUpdate);
    }

    //delete
    public void delete (Long customerId){
        customerRepository.deleteById(customerId);
    }

    //derived query methods
    public List<Customer> findCustomerByStatus(CustomerStatus status){
        return customerRepository.findCustomerByStatus(status);
    }

    public List<Customer> findCustomersWithMileageOver100k(){
        return customerRepository.findCustomersByCustomerMileageGreaterThan(100000);
    }
}
