package com.ironhack.labjpawithspringdata.service;

import com.ironhack.labjpawithspringdata.model.Flight;
import com.ironhack.labjpawithspringdata.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> getAllFlight() {
        return flightRepository.findAll();
    }

    public Flight create(Flight flight) {
        return flightRepository.save(flight);
    }


}
