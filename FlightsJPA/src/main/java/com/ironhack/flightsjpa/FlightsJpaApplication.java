package com.ironhack.flightsjpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ironhack.flightsjpa.enums.Status;
import com.ironhack.flightsjpa.model.Customer;
import com.ironhack.flightsjpa.repository.FlightsBookingRepository;
import com.ironhack.flightsjpa.repository.FlightsRepository;
import com.ironhack.flightsjpa.repository.CustomerRepository;
import com.ironhack.flightsjpa.model.Flights;
import com.ironhack.flightsjpa.model.FlightsBooking;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class FlightsJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlightsJpaApplication.class, args);
    }

    @Bean
     CommandLineRunner loadData(FlightsBookingRepository flightsBookingRepository,
                          CustomerRepository customerRepository,
                          FlightsRepository flightsRepository) {
        return args -> {

            // --- CUSTOMERS ---
            Customer c1 = new Customer("Agustine Riviera", Status.SILVER, 115235);
            Customer c2 = new Customer("Tom Jones", Status.GOLD, 205767);
            Customer c3 = new Customer("Jessica James", Status.SILVER, 127656);
            customerRepository.saveAll(List.of(c1, c2, c3));

            // --- FLIGHTS ---
            Flights f1 = new Flights("DL143", "Boeing 747", 400, 135);
            Flights f2 = new Flights("DL122", "Airbus A330", 236, 4370);
            Flights f3 = new Flights("DL53", "Boeing 777", 264, 2078);
            flightsRepository.saveAll(List.of(f1, f2, f3));

            FlightsBooking b1 = new FlightsBooking(c1.getCustomerId(), f1.getFlight_id());
            FlightsBooking b2 = new FlightsBooking(c2.getCustomerId(), f2.getFlight_id());
            FlightsBooking b3 = new FlightsBooking(c3.getCustomerId(), f3.getFlight_id());
            flightsBookingRepository.saveAll(List.of(b1, b2, b3));

            System.out.println("✅ Sample data successfully loaded into the database!");
        };
    }

}
