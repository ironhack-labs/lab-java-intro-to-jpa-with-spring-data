package com.ironhack.labjpawithspringdata.demo;

import com.ironhack.labjpawithspringdata.model.Flight;
import com.ironhack.labjpawithspringdata.service.FlightService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoaderFlight implements CommandLineRunner {

    private final FlightService flightService;

    public DataLoaderFlight(FlightService flightService) {
        this.flightService = flightService;
    }

    @Override
    public void run(String... args) throws  Exception {

        System.out.println("Loading Initial Flights Data...");

        if(!flightService.getAllFlight().isEmpty()){
            System.out.println("Loading Flights...");
            return;
        }

        var flight1 = new Flight("DL143", "Boeing 747", 400, 135);
        var flight2 = new Flight("DL122", "Airbus A330", 236, 4370);
        var flight3 = new Flight("DL222", "Boeing 777", 400, 135);

        flightService.create(flight1);
        flightService.create(flight2);
        flightService.create(flight3);

        System.out.println("Flights Loaded Successfully...");

    }
}
