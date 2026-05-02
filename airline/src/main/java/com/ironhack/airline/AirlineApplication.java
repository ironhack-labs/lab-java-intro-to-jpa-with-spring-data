package com.ironhack.airline;

import com.ironhack.airline.enums.CustomerStatus;
import com.ironhack.airline.model.Customer;
import com.ironhack.airline.model.Flight;
import com.ironhack.airline.model.FlightBooking;
import com.ironhack.airline.repository.CustomerRepository;
import com.ironhack.airline.repository.FlightBookingRepository;
import com.ironhack.airline.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AirlineApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirlineApplication.class, args);
	}

	@Bean
	public CommandLineRunner run (CustomerRepository customerRepo,
	                              FlightRepository flightRepo,
								  FlightBookingRepository bookingRepo) {
		return args -> {
			System.out.println("--- Initializing save data ---");

			// CREATE AND SAVE CUSTOMERS
			Customer alice = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
			Customer bob = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER, 60000));
			Customer charlie = customerRepo.save(new Customer("Charlie", CustomerStatus.NONE, 5000));

			// CREATE AND SAVE FLIGHTS
			Flight flight1 = flightRepo.save(new Flight("AB123", "Boeing 747", 300, 400));
			Flight flight2 = flightRepo.save(new Flight("DL456", "Airbus A320", 150, 200));
			Flight flight3 = flightRepo.save(new Flight("UA789", "Boeing 777", 250, 1000));

			// CREATE AND SAVE BOOKINGS
			bookingRepo.save(new FlightBooking(alice.getId(), flight1.getId()));
			bookingRepo.save(new FlightBooking(bob.getId(), flight2.getId()));
			bookingRepo.save(new FlightBooking(charlie.getId(), flight3.getId()));


			System.out.println("--- STATUS DATABASE POPULATED SUCCESSFULLY --- ");


		};
	}

}
