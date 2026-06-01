package com.ironhack.lab;

import com.ironhack.lab.model.Customer;
import com.ironhack.lab.model.CustomerStatus;
import com.ironhack.lab.model.Flight;
import com.ironhack.lab.model.FlightBooking;
import com.ironhack.lab.repository.CustomerRepository;
import com.ironhack.lab.repository.FlightBookingRepository;
import com.ironhack.lab.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IntroJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntroJpaApplication.class, args);
    }

    @Bean
    CommandLineRunner run(
            CustomerRepository customerRepository,
            FlightRepository flightRepository,
            FlightBookingRepository flightBookingRepository) {
        return args -> {
            Customer alice = customerRepository.save(new Customer("Alice Johnson", CustomerStatus.GOLD, 120000));
            Customer bob = customerRepository.save(new Customer("Bob Smith", CustomerStatus.SILVER, 85000));
            Customer carla = customerRepository.save(new Customer("Carla Ruiz", CustomerStatus.NONE, 25000));

            Flight flightOne = flightRepository.save(new Flight("AB123", "Boeing 747", 300, 400));
            Flight flightTwo = flightRepository.save(new Flight("CD456", "Airbus A320", 180, 900));
            Flight flightThree = flightRepository.save(new Flight("EF789", "Boeing 787", 240, 3500));

            flightBookingRepository.save(new FlightBooking(alice.getId(), flightOne.getId()));
            flightBookingRepository.save(new FlightBooking(alice.getId(), flightThree.getId()));
            flightBookingRepository.save(new FlightBooking(bob.getId(), flightTwo.getId()));
            flightBookingRepository.save(new FlightBooking(carla.getId(), flightOne.getId()));

            System.out.println("Gold customers: " + customerRepository.findByStatus(CustomerStatus.GOLD).size());
            System.out.println("High mileage customers: " + customerRepository.findByTotalMilesFlownGreaterThan(100000).size());
            System.out.println("Alice bookings: " + flightBookingRepository.findByCustomerId(alice.getId()).size());
            System.out.println("Flight AB123 bookings: " + flightBookingRepository.findByFlightId(flightOne.getId()).size());
        };
    }
}
