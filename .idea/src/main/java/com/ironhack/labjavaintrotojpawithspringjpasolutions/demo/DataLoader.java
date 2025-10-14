package com.ironhack.labjavaintrotojpawithspringjpasolutions.demo;

import com.ironhack.labjavaintrotojpawithspringjpasolutions.Enum.Status;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Booking;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Customer;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Flight;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.repository.BookingRepository;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.repository.CustomerRepository;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DataLoader{

    public static void main(String[] args) {
        SpringApplication.run(DataLoader.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          BookingRepository bookingRepo) {
        return args -> {
            Customer alice = customerRepo.save(new Customer("Alice", Status.GOLD, 120000));
            Customer bob = customerRepo.save(new Customer("Bob", Status.SILVER, 80000));
            Customer carol = customerRepo.save(new Customer("Carol", Status.NONE, 20000));
            Flight flight = flightRepo.save(new Flight("AB123",  300,"Boeing 747", 400));
            Flight flight2 = flightRepo.save(new Flight("CD456", 500, "Airbus A320", 200));
            Flight flight3 = flightRepo.save(new Flight("EF789", 1000, "Boeing 777", 350));
            bookingRepo.save(new Booking(alice.getCustomerId(), flight.getFlightId()));
            bookingRepo.save(new Booking(bob.getCustomerId(), flight2.getFlightId()));
            bookingRepo.save(new Booking(carol.getCustomerId(), flight3.getFlightId()));
        };
    }
}