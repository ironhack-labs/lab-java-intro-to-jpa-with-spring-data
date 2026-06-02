package com.workshop.week7;

import com.workshop.week7.models.Customer;
import com.workshop.week7.models.CustomerStatus;
import com.workshop.week7.models.Flight;
import com.workshop.week7.models.FlightBooking;
import com.workshop.week7.repositories.CustomerRepository;
import com.workshop.week7.repositories.FlightBookingRepository;
import com.workshop.week7.repositories.FlightRepository;
import jakarta.servlet.annotation.WebServlet;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Week7Application {

    public static void main(String[] args) {
        SpringApplication.run(Week7Application.class, args);
    }

    @Bean
    CommandLineRunner run(
            CustomerRepository customerRepo,
            FlightRepository flightRepo,
            FlightBookingRepository bookingRepo){

        return  args -> {

            Customer alice = customerRepo.save(
                    new Customer("Alice", CustomerStatus.GOLD, 120000)
            );

            Customer bob = customerRepo.save(
                    new Customer("Bob", CustomerStatus.SILVER, 85000)
            );

            Customer carol = customerRepo.save(
                    new Customer("Carol", CustomerStatus.NONE, 25000)
            );

            Flight flight1 = flightRepo.save(
                    new Flight("AB123", "Boeing 747", 300, 400)
            );

            Flight flight2 = flightRepo.save(
                    new Flight("CD456", "Airbus A320", 220, 700)
            );

            Flight flight3 = flightRepo.save(
                    new Flight("EF789", "Boeing 777", 350, 1000)
            );

            bookingRepo.save(new FlightBooking(alice.getId().intValue(), flight1.getId().intValue()));

            bookingRepo.save(new FlightBooking(bob.getId().intValue(), flight2.getId().intValue()));

            bookingRepo.save(new FlightBooking(carol.getId().intValue(), flight3.getId().intValue()));

        };

    }

}
