package com.example.demo;

import com.example.demo.model.*;
import com.example.demo.respository.*;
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
            Customer bob = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER,80000));
            Customer carol = customerRepo.save(new Customer("Carol", CustomerStatus.NONE,5000));

            Flight flight1 = flightRepo.save(new Flight("AB123","Boeing 747",300,400));
            Flight flight2 = flightRepo.save(new Flight("CD456", "Airbur A320",200,250));
            Flight flight3 = flightRepo.save(new Flight("EF789","Boeing 737",180,300));

            bookingRepo.save(new FlightBooking(alice.getId(), flight1.getId()));
            bookingRepo.save(new FlightBooking(bob.getId(), flight2.getId()));
            bookingRepo.save(new FlightBooking(carol.getId(), flight3.getId()));

            System.out.println("GOLD customers: " + customerRepo.findByStatus(CustomerStatus.GOLD));

            System.out.println("High mileage customers (>100000): " +
                    customerRepo.findByTotalMilesFlownGreaterThan(100000));

            System.out.println("Bookings for Alice: " + bookingRepo.findByCustomerId(alice.getId()));

            System.out.println("Bookings for flight AB123: " + bookingRepo.findByFlightId(flight1.getId()));




        };
    }

}
