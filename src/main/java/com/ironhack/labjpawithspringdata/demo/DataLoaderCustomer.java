package com.ironhack.labjpawithspringdata.demo;

import com.ironhack.labjpawithspringdata.enums.CustomerStatus;
import com.ironhack.labjpawithspringdata.model.Customer;
import com.ironhack.labjpawithspringdata.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoaderCustomer implements CommandLineRunner {

    private final CustomerService customerService;

    public DataLoaderCustomer(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Override
    public void run(String...arg) throws Exception {

        System.out.println("Loading Initial Customer Data...");

        if(!customerService.getAll().isEmpty()){
            System.out.println("Loading Customer Data...");
            return;
        }

        var customer1 = new Customer("Agustine Riviera", CustomerStatus.SILVER, 115235);
        var customer2 = new Customer("Alaina Sepulvida", CustomerStatus.NONE, 6008);
        var customer3 = new Customer("Tom Jones", CustomerStatus.GOLD, 205767);

        customerService.create(customer1);
        customerService.create(customer2);
        customerService.create(customer3);

        System.out.println("Customer Data Load Complete.");
    }

}
