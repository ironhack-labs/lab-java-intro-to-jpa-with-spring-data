package com.ironhack.helloairlines.controller;

import com.ironhack.helloairlines.enums.CustomerStatus;
import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.model.Customer;
import com.ironhack.helloairlines.service.CustomerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    //CRUD
    //read
    @GetMapping("/customers")
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/customers/{customerId}")
    public Customer getCustomerByCustomerId(@PathVariable Long customerId){
        return customerService.getCustomerByCustomerId(customerId);
    }

    //create
    @PostMapping("/customers")
    public Customer create(@RequestBody Customer customer){
        return customerService.create(customer);
    }

    //update
    @PutMapping("/customers/{customerId}")
    public Customer update(@PathVariable Long customerId, @RequestBody Customer customer){
        return customerService.update(customerId, customer);
    }

    //delete
    @DeleteMapping("/customers/delete/{customerId}")
    public void delete (@PathVariable Long customerId){
        customerService.delete(customerId);
    }


    //derived query methods
    @GetMapping("/customers/customers-by-status/{status}")
    public List<Customer> getCustomersByStatus(@PathVariable CustomerStatus status){
        return customerService.findCustomerByStatus(status);
    }

    @GetMapping("/customers/mileage-over-100k")
    public List<Customer> getCustomersWithMileageOver100k(){
        return customerService.findCustomersWithMileageOver100k();
    }
}
