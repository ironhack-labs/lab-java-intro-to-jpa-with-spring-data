package com.ironhack.lab_semana7;

import com.ironhack.lab_semana7.enums.CustomerStatus;
import com.ironhack.lab_semana7.model.Customer;
import com.ironhack.lab_semana7.model.Flight;
import com.ironhack.lab_semana7.model.FlightBooking;
import com.ironhack.lab_semana7.repository.CustomerRepository;
import com.ironhack.lab_semana7.repository.FlightBookingRepository;
import com.ironhack.lab_semana7.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LabSemana7Application {

    public static void main(String[] args) {
        SpringApplication.run(LabSemana7Application.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          FlightBookingRepository bookingRepo) {
        return args -> {
            if (customerRepo.count() == 0 && flightRepo.count() == 0 && bookingRepo.count() == 0) {
            Customer alice = customerRepo.save(
                    new Customer("Alice", CustomerStatus.GOLD, 120000)
            );

            Customer bob = customerRepo.save(
                    new Customer("Bob", CustomerStatus.SILVER, 80000)
            );

            Customer charlie = customerRepo.save(
                    new Customer("Charlie", CustomerStatus.NONE, 30000)
            );

            Flight flight1 = flightRepo.save(
                    new Flight("AB123", "Boeing 747", 300, 400)
            );

            Flight flight2 = flightRepo.save(
                    new Flight("CD456", "Airbus A320", 180, 250)
            );

            Flight flight3 = flightRepo.save(
                    new Flight("EF789", "Boeing 777", 350, 600)
            );

            bookingRepo.save(new FlightBooking(alice.getId(), flight1.getId()));
            bookingRepo.save(new FlightBooking(bob.getId(), flight2.getId()));
            bookingRepo.save(new FlightBooking(charlie.getId(), flight3.getId()));

            System.out.println("=== Customers GOLD ===");
            customerRepo.findByStatus(CustomerStatus.GOLD)
                    .forEach(customer -> System.out.println(customer.getName()));

            System.out.println("=== Bookings for Alice ===");
            bookingRepo.findByCustomerId(alice.getId())
                    .forEach(booking -> System.out.println("Booking ID: " + booking.getId()));
        };
        };
    }
}