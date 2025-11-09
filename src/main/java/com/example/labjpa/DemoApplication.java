package com.example.labjpa;

import com.example.labjpa.entity.*;
import com.example.labjpa.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          FlightBookingRepository bookingRepo) {
        return args -> {
            Customer alice = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
            Customer bob = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER, 60000));
            Flight flight = flightRepo.save(new Flight("AB123", "Boeing 747", 300, 4000));
            bookingRepo.save(new FlightBooking(alice.getId(), flight.getId()));
            bookingRepo.save(new FlightBooking(bob.getId(), flight.getId()));
        };
    }
}
