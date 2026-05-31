package com.ironhack.introjpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IntroToJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntroToJpaApplication.class, args);
	}

	@Bean
	CommandLineRunner run(CustomerRepository customerRepository,
						  FlightRepository flightRepository,
						  FlightBookingRepository flightBookingRepository) {
		return args -> {
			Customer maria = customerRepository.save(new Customer("Maria", CustomerStatus.GOLD, 120000));
			Customer tom = customerRepository.save(new Customer("Tom", CustomerStatus.SILVER, 85000));
			Customer sam = customerRepository.save(new Customer("Sam", CustomerStatus.NONE, 6000));

			Flight flight1 = flightRepository.save(new Flight("DL143", "Boeing 747", 400, 135));
			Flight flight2 = flightRepository.save(new Flight("DL122", "Airbus A330", 236, 4370));
			Flight flight3 = flightRepository.save(new Flight("DL222", "Boeing 777", 264, 1765));

			flightBookingRepository.save(new FlightBooking(maria.getId(), flight1.getId()));
			flightBookingRepository.save(new FlightBooking(maria.getId(), flight2.getId()));
			flightBookingRepository.save(new FlightBooking(tom.getId(), flight3.getId()));
			flightBookingRepository.save(new FlightBooking(sam.getId(), flight1.getId()));
		};
	}
}