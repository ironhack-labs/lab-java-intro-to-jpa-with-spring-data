package com.example.demo.demo;

import com.example.demo.enums.CustomerStatus;
import com.example.demo.model.Customer;
import com.example.demo.model.Flight;
import com.example.demo.model.FlightBooking;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.FlightBookingRepository;
import com.example.demo.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final FlightRepository flightRepository;
    private final CustomerRepository customerRepository;
    private final FlightBookingRepository flightBookingRepository;

    @Override
    public void run(String... args) throws Exception {

        Customer customer1 = customerRepository.save(new Customer(null, "Alice", CustomerStatus.GOLD,100000));
        Flight flight1 = flightRepository.save(new Flight(null, "AB123", "Boeing 747", 50000, 300));

        flightBookingRepository.save(new FlightBooking(null, customer1.getId().intValue(), flight1.getId().intValue()));

        System.out.println("---DATOS CARGADOS---");

        System.out.println("Clientes Gold");
        customerRepository.findByStatus(CustomerStatus.GOLD).forEach(System.out::println);

        System.out.println("Reservas del cliente 1");
        flightBookingRepository.findByCustomerId(customer1.getId().intValue()).forEach(System.out::println);

        System.out.println("Clientes con mas de 100,000 millas");
        customerRepository.findByTotalMileageGreaterThan(100000).forEach(System.out::println);

    }
}
