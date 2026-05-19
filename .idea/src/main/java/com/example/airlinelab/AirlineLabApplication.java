package com.example.airlinelab;

import com.example.airlinelab.enums.CustomerStatus;
import com.example.airlinelab.model.Customer;
import com.example.airlinelab.model.Customer;
import com.example.airlinelab.model.Flight;
import com.example.airlinelab.model.FlightBooking;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import repository.CustomerRepository;
import repository.FlightBookingRepository;

import java.util.List;

@SpringBootApplication
public class AirlineLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(AirlineLabApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepository,
                          FlightRepository flightRepository,
                          FlightBookingRepository bookingRepository) {
        return args -> {
            // 1. Inserimento di almeno 3 record per tabella
            Customer alice = customerRepository.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
            Customer bob = customerRepository.save(new Customer("Bob", CustomerStatus.SILVER, 45000));
            Customer charlie = customerRepository.save(new Customer("Charlie", CustomerStatus.SILVER, 5000));

            Flight flight1 = flightRepository.save(new Flight("AB123", "Boeing 747", 300, 400));
            Flight flight2 = flightRepository.save(new Flight("CD456", "Airbus A320", 180, 800));
            Flight flight3 = flightRepository.save(new Flight("EF789", "Boeing 777", 350, 1200));

            bookingRepository.save(new FlightBooking(alice.getId(), flight1.getId()));
            bookingRepository.save(new FlightBooking(bob.getId(), flight2.getId()));
            bookingRepository.save(new FlightBooking(charlie.getId(), flight3.getId()));

            // Prenotazione aggiuntiva per testare la query su Alice
            bookingRepository.save(new FlightBooking(alice.getId(), flight3.getId()));

            System.out.println("--- Dati di esempio salvati con successo! ---");

            // 2. Test del metodo findByStatus in CustomerRepository
            System.out.println("\n--- Test CustomerRepository.findByStatus(CustomerStatus.GOLD) ---");
            List<Customer> goldCustomers = customerRepository.findByStatus(CustomerStatus.GOLD);
            goldCustomers.forEach(c -> System.out.println("Cliente Gold trovato: " + c.getName()));

            // 3. Test del metodo findByCustomerId in FlightBookingRepository
            System.out.println("\n--- Test FlightBookingRepository.findByCustomerId(alice.getId()) ---");
            List<FlightBooking> aliceBookings = bookingRepository.findByCustomerId(alice.getId());
            aliceBookings.forEach(b -> System.out.println("Prenotazione trovata - ID Volo: " + b.getFlightId()));
        };
    }
}