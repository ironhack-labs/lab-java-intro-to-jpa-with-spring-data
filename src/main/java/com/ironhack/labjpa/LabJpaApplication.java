package com.ironhack.labjpa;

import com.ironhack.labjpa.enums.CustomerStatus;
import com.ironhack.labjpa.model.*;
import com.ironhack.labjpa.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LabJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabJpaApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          FlightBookingRepository bookingRepo) {
        return args -> {
            // Crear 3 clientes
            Customer alice = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
            Customer bob = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER, 75000));
            Customer charlie = customerRepo.save(new Customer("Charlie", CustomerStatus.NONE, 5000));

            // Crear 3 vuelos
            Flight flight1 = flightRepo.save(new Flight("AB123", "Boeing 747", 300, 400));
            Flight flight2 = flightRepo.save(new Flight("CD456", "Airbus A380", 500, 600));
            Flight flight3 = flightRepo.save(new Flight("EF789", "Boeing 737", 180, 200));

            // Crear 3 reservas
            bookingRepo.save(new FlightBooking(alice.getId(), flight1.getId()));
            bookingRepo.save(new FlightBooking(bob.getId(), flight2.getId()));
            bookingRepo.save(new FlightBooking(charlie.getId(), flight3.getId()));

            System.out.println("Datos de prueba cargados exitosamente!");

            // Probar los métodos de consulta
            System.out.println("\nClientes con status GOLD:");
            customerRepo.findByStatus(CustomerStatus.GOLD).forEach(System.out::println);

            System.out.println("\nClientes con más de 100000 millas:");
            customerRepo.findByTotalMilesGreaterThan(100000).forEach(System.out::println);

            System.out.println("\nReservas del cliente 1:");
            bookingRepo.findByCustomerId(1).forEach(System.out::println);
        };
    }
}
