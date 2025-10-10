package com.ironhack.helloairlines.demo;

import com.ironhack.helloairlines.enums.CustomerStatus;
import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.model.Customer;
import com.ironhack.helloairlines.model.Flight;
import com.ironhack.helloairlines.repository.BookingRepository;
import com.ironhack.helloairlines.repository.CustomerRepository;
import com.ironhack.helloairlines.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepository,
                               FlightRepository flightRepository,
                               BookingRepository bookingRepository){
        return args -> {
            Customer customer1 = customerRepository.save(new Customer("Agustine Riviera", CustomerStatus.SILVER, 115235));
            Customer customer2 = customerRepository.save(new Customer("Alaina Sepulvida", CustomerStatus.NONE, 6008));
            Customer customer3 = customerRepository.save(new Customer("Tom Jones", CustomerStatus.GOLD, 205767));

            Flight flight1 = flightRepository.save(new Flight("DL143", 400, 135));
            Flight flight2 = flightRepository.save(new Flight("DL122", 236, 4370));
            Flight flight3 = flightRepository.save(new Flight("DL53", 264, 2078));

            Booking booking1 = bookingRepository.save(new Booking(1, 1));
            Booking booking2 = bookingRepository.save(new Booking(2, 1));
            Booking booking3 = bookingRepository.save(new Booking(3, 3));
        };
    }
}

//import org.springframework.stereotype.Component;

//@Component
//public class DataLoader implements CommandLineRunner {

//private final CustomerRepository customerRepository;
//private final FlightRepository flightRepository;
//private final BookingRepository bookingRepository;
//
////constructor
//public DataLoader
//(
//        CustomerRepository customerRepository,
//        FlightRepository flightRepository,
//        BookingRepository bookingRepository
//){
//    this.customerRepository = customerRepository;
//    this.flightRepository = flightRepository;
//    this.bookingRepository = bookingRepository;
//}
//
//    @Override
//    public void run(String... args) {
//
//        System.out.println("Loading initial data...");
//
//        if (employeeRepository.count() == 0) {
//            System.out.println("Number of employees in database: " + employeeRepository.count());
//
//              Customer customer1 = customerRepository.save(new Customer("Agustine Riviera", CustomerStatus.SILVER, 115235));
//              Customer customer2 = customerRepository.save(new Customer("Alaina Sepulvida", CustomerStatus.NONE, 6008));
//              Customer customer3 = customerRepository.save(new Customer("Tom Jones", CustomerStatus.GOLD, 205767));
//
//              Flight flight1 = flightRepository.save(new Flight("DL143", 400, 135));
//              Flight flight2 = flightRepository.save(new Flight("DL122", 236, 4370));
//              Flight flight3 = flightRepository.save(new Flight("DL53", 264, 2078));
//
//              Booking booking1 = bookingRepository.save(new Booking(customer1, flight1));
//              Booking booking2 = bookingRepository.save(new Booking(customer2, flight1));
//              Booking booking3 = bookingRepository.save(new Booking(customer3, flight3));
//        } else {
//            System.out.println("Employees already exist in the database. Skipping data loading.");
//        }
//    }
//}
