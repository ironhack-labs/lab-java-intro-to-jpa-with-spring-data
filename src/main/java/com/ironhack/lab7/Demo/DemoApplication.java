package com.ironhack.lab7.Demo;

import com.ironhack.lab7.Enum.CustomerStatus;
import com.ironhack.lab7.Model.Customer;
import com.ironhack.lab7.Model.Flight;
import com.ironhack.lab7.Model.FlightBooking;
import com.ironhack.lab7.Repository.CustomerRepository;
import com.ironhack.lab7.Repository.FlightBookingRepository;
import com.ironhack.lab7.Repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo, FlightRepository flightRepo, FlightBookingRepository flightBookingRepo)
        {
        return args -> {

            Customer augustine = customerRepo.save(new Customer("Augustine Rivera", 115235, CustomerStatus.SILVER));
            Customer aliana = customerRepo.save(new Customer("Aliana Sepulvida", 6008, CustomerStatus.NONE));
            Customer tom = customerRepo.save(new Customer("Tom Jones",205765,CustomerStatus.GOLD));

            Flight f1 = flightRepo.save(new Flight("DL143","Boeing 747",135,400));
            Flight f2 = flightRepo.save(new Flight("DL122","Airbus A330",4370,236));
            Flight f3 = flightRepo.save(new Flight("DL53", "Boeing 777",2078,264));

            flightBookingRepo.save(new FlightBooking(augustine.getId(), f1.getId()));
            flightBookingRepo.save(new FlightBooking(aliana.getId(), f2.getId()));
            flightBookingRepo.save(new FlightBooking(tom.getId(), f3.getId()));

        };
        }

}



