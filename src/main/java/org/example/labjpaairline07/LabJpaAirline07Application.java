package org.example.labjpaairline07;

import org.example.labjpaairline07.entity.Customer;
import org.example.labjpaairline07.entity.Flight;
import org.example.labjpaairline07.entity.FlightBooking;
import org.example.labjpaairline07.enums.CustomerStatus;
import org.example.labjpaairline07.repository.CustomerRepository;
import org.example.labjpaairline07.repository.FlightRepository;
import org.example.labjpaairline07.repository.FlightBookingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LabJpaAirline07Application {

    public static void main(String[] args) {
        SpringApplication.run(LabJpaAirline07Application.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          FlightBookingRepository bookingRepo) {
        return args -> {
            Customer alice = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
            Customer bob   = customerRepo.save(new Customer("Bob",   CustomerStatus.SILVER, 45000));
            Customer carol = customerRepo.save(new Customer("Carol", CustomerStatus.NONE, 8000));

            Flight f1 = flightRepo.save(new Flight("AB123", "Boeing 747",  300, 400));
            Flight f2 = flightRepo.save(new Flight("IB456", "Airbus A320", 180, 250));
            Flight f3 = flightRepo.save(new Flight("VY789", "Boeing 737",  150, 320));

            bookingRepo.save(new FlightBooking(alice.getId(), f1.getId()));
            bookingRepo.save(new FlightBooking(bob.getId(),   f2.getId()));
            bookingRepo.save(new FlightBooking(carol.getId(), f3.getId()));

            System.out.println("--- Clientes GOLD ---");
            customerRepo.findByStatus(CustomerStatus.GOLD)
                    .forEach(c -> System.out.println(c.getName()));

            System.out.println("--- Bookings de Alice ---");
            bookingRepo.findByCustomerId(alice.getId())
                    .forEach(b -> System.out.println("FlightId: " + b.getFlightId()));
        };
    }
}