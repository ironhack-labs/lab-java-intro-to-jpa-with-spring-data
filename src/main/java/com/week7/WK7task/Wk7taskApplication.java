package com.week7.WK7task;

import com.week7.WK7task.Model.Customer;
import com.week7.WK7task.Model.CustomerStatus;
import com.week7.WK7task.Model.Flight;
import com.week7.WK7task.Model.FlightBooking;
import com.week7.WK7task.Repositories.CustomerRepository;
import com.week7.WK7task.Repositories.FlightBookingRepository;
import com.week7.WK7task.Repositories.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Wk7taskApplication {

	public static void main(String[] args) {
		SpringApplication.run(Wk7taskApplication.class, args);
	}

	@Bean
	CommandLineRunner run(CustomerRepository customerRepo,
						  FlightRepository flightRepo,
						  FlightBookingRepository bookingRepo) {
		return args -> {

			// customers from previous weeks SQL:
			Customer ana = customerRepo.save(
					new Customer("Ana Janco", CustomerStatus.SILVER, 136773)
			);
			Customer jennifer = customerRepo.save(
					new Customer("Jennifer Cortez", CustomerStatus.GOLD, 300582)
			);
			Customer christian = customerRepo.save(
					new Customer("Christian Janco", CustomerStatus.SILVER, 14642)
			);

			// Flights

			Flight dl53 = flightRepo.save(
					new Flight("DL53", "Boeing 777", 264, 2078)
			);

			Flight dl222 = flightRepo.save(
					new Flight("DL222", "Boeing 777", 264, 1765)
			);

			Flight dl37 = flightRepo.save(
					new Flight("DL37", "Boeing 747", 400, 531)
			);

			// Bookings:
			bookingRepo.save(
					new FlightBooking(ana.getId(), dl53.getId())
			);
			bookingRepo.save(
					new FlightBooking(jennifer.getId(), dl222.getId())
			);
			bookingRepo.save(
					new FlightBooking(christian.getId(), dl37.getId())
			);
		};

		/// SQL COMMANDS ON H2
		// SELECT * FROM customers WHERE TOTAL_CUSTOMER_MILEAGE > 100000
		// SELECT * FROM customers WHERE status = 'GOLD';
		// SELECT * FROM customers WHERE name LIKE 'A%';
		// SELECT * FROM flights WHERE aircraft LIKE 'Boeing%';
		// SELECT * FROM flights WHERE total_seats > 250;

	}

}
