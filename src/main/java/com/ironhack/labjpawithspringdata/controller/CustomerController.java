package com.ironhack.labjpawithspringdata.controller;

import com.ironhack.labjpawithspringdata.enums.CustomerStatus;
import com.ironhack.labjpawithspringdata.model.Customer;
import com.ironhack.labjpawithspringdata.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAll() {
        return customerService.getAll();
    }

    @PostMapping
    public Customer create(@RequestBody Customer customer) {
        return customerService.create(customer);
    }

    @GetMapping("/customerstatus/{status}")
    public List<Customer> findByStatus(@PathVariable CustomerStatus status) {
        return customerService.findByStatus(status);
    }

    @GetMapping("/mileage")
    public List<Customer> findAllByMileageGreaterThan(@RequestParam int mileage) {
        return customerService.findAllByMileageGreaterThan(mileage);
    }


}
