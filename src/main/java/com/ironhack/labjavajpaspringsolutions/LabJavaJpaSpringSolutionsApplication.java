package com.ironhack.labjavajpaspringsolutions;

import com.ironhack.labjavajpaspringsolutions.enums.CustomerStatus;
import com.ironhack.labjavajpaspringsolutions.model.Customer;
import com.ironhack.labjavajpaspringsolutions.model.Flight;
import com.ironhack.labjavajpaspringsolutions.model.FlightBooking;
import com.ironhack.labjavajpaspringsolutions.repository.CustomerRepository;
import com.ironhack.labjavajpaspringsolutions.repository.FlightBookingRepository;
import com.ironhack.labjavajpaspringsolutions.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class LabJavaJpaSpringSolutionsApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabJavaJpaSpringSolutionsApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepo,
                          FlightRepository flightRepo,
                          FlightBookingRepository bookingRepo) {
        return args -> {
            Customer c1 = customerRepo.save(new Customer("Alice", CustomerStatus.GOLD, 120000));
            Customer c2 = customerRepo.save(new Customer("Bob", CustomerStatus.SILVER, 8000));
            Customer c3 = customerRepo.save(new Customer("Joanna", CustomerStatus.NONE, 780000));
            Customer c4 = customerRepo.save(new Customer("George", CustomerStatus.GOLD, 17555));
            Customer c5 = customerRepo.save(new Customer("Karol", CustomerStatus.GOLD, 156));
            Customer c6 = customerRepo.save(new Customer("Liam", CustomerStatus.GOLD, 95000));
            Customer c7 = customerRepo.save(new Customer("Emma", CustomerStatus.SILVER, 43000));
            Customer c8 = customerRepo.save(new Customer("Noah", CustomerStatus.NONE, 1200));
            Customer c9 = customerRepo.save(new Customer("Olivia", CustomerStatus.GOLD, 670000));
            Customer c10 = customerRepo.save(new Customer("Ethan", CustomerStatus.SILVER, 8900));


            Flight f1 = flightRepo.save(new Flight("AB123", "Boeing 747", 300, 400));
            Flight f2 = flightRepo.save(new Flight("CD456", "Airbus A320", 180, 250));
            Flight f3 = flightRepo.save(new Flight("EF789", "Boeing 777", 350, 500));
            Flight f4 = flightRepo.save(new Flight("IJ345", "Bombardier CS300", 120, 200));

            bookingRepo.save(new FlightBooking(c1.getId(), f1.getId()));
            bookingRepo.save(new FlightBooking(c2.getId(), f1.getId()));
            bookingRepo.save(new FlightBooking(c3.getId(), f1.getId()));
            bookingRepo.save(new FlightBooking(c4.getId(), f2.getId()));
            bookingRepo.save(new FlightBooking(c5.getId(), f2.getId()));
            bookingRepo.save(new FlightBooking(c6.getId(), f3.getId()));
            bookingRepo.save(new FlightBooking(c7.getId(), f4.getId()));
            bookingRepo.save(new FlightBooking(c8.getId(), f4.getId()));
            bookingRepo.save(new FlightBooking(c9.getId(), f4.getId()));
            bookingRepo.save(new FlightBooking(c10.getId(), f4.getId()));

            bookingRepo.save(new FlightBooking(c1.getId(), f2.getId()));
            bookingRepo.save(new FlightBooking(c1.getId(), f3.getId()));
            bookingRepo.save(new FlightBooking(c2.getId(), f4.getId()));
            bookingRepo.save(new FlightBooking(c3.getId(), f4.getId()));
            bookingRepo.save(new FlightBooking(c4.getId(), f4.getId()));

            //----------------------------------------------------------------------------------------------------------
            //  4. Add a query method in CustomerRepository to find customers by status:

            List<Customer> goldList = customerRepo.findCustomersByCustomerStatus(CustomerStatus.GOLD);
            System.out.println("Gold Customers: ");
            goldList.forEach(c -> System.out.println(c.getName()));

            List<Customer> silverList = customerRepo.findCustomersByCustomerStatus(CustomerStatus.SILVER);
            System.out.println("Silver Customers: ");
            silverList.forEach(c -> System.out.println(c.getName()));

            List<Customer> noneList = customerRepo.findCustomersByCustomerStatus(CustomerStatus.NONE);
            System.out.println("No Status Customers: ");
            noneList.forEach(c -> System.out.println(c.getName()));

            //----------------------------------------------------------------------------------------------------------
            //  5. Add a query method in FlightBookingRepository to find bookings by customer ID:

            List<FlightBooking> booking = bookingRepo.findAllByCustomerId(1);
            Customer customer = customerRepo.findById(1).orElse(null);
            if (customer != null){
                System.out.println("The customer: " + customer.getName() + " has the following flights booked: ");

                booking.forEach(b -> {
                    Flight flight = flightRepo.findById(b.getFlightId()).orElse(null);
                    if (flight != null) {
                        System.out.println(flight.getFlightNumber());
                    }
                });
            }else{
                System.out.println("No customer found with this id: ");
            }

            //----------------------------------------------------------------------------------------------------------
            //  * Add a method in FlightBookingRepository to find bookings by flight ID

            List<FlightBooking> booking2 = bookingRepo.findAllByFlightId(3);
            Flight flight = flightRepo.findById(1).orElse(null);
            if (flight != null){
                System.out.println("The flight: " + flight.getFlightNumber() + " has the following customers: ");

                booking2.forEach(b -> {
                    Customer customer2 = customerRepo.findById(b.getCustomerId()).orElse(null);
                    if (customer2 != null) {
                        System.out.println(customer2.getName());
                    }
                });
            }else{
                System.out.println("No booking found with this flight id: ");
            }

            //----------------------------------------------------------------------------------------------------------
            //  * Add a method in CustomerRepository to find customers with mileage over 100,000

            List<Customer> over100k = customerRepo.findCustomersByTotalMileageFlownGreaterThan(100000);
            System.out.println("Over 1000 Customers: ");
            over100k.forEach(c -> System.out.println(c.getName()));

        };
    }
}