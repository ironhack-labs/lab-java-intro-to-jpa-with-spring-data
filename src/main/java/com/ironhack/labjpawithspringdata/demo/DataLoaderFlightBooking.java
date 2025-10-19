package com.ironhack.labjpawithspringdata.demo;

import com.ironhack.labjpawithspringdata.model.FlightBooking;
import com.ironhack.labjpawithspringdata.service.FlightBookingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoaderFlightBooking implements CommandLineRunner {

    private final FlightBookingService flightBookingService;

    public DataLoaderFlightBooking(FlightBookingService flightBookingService) {
        this.flightBookingService = flightBookingService;
    }

    @Override
    public void run(String... args)throws Exception {

        System.out.println("Loading Initial Flight Booking Data...");

        if(!flightBookingService.getAllFlightBooking().isEmpty()){
            System.out.println("Loading Flight Booking Data...");
            return;
        }

        var flightBooking1 = new FlightBooking(1, 101);
        var flightBooking2 = new FlightBooking(2, 201);
        var flightBooking3 = new FlightBooking(3, 301);

        flightBookingService.create(flightBooking1);
        flightBookingService.create(flightBooking2);
        flightBookingService.create(flightBooking3);

        System.out.println("Flight Booking Data Loaded Successfully.");
    }
}
