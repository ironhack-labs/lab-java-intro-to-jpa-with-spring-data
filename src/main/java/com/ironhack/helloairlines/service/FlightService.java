package com.ironhack.helloairlines.service;

import com.ironhack.helloairlines.model.Flight;
import com.ironhack.helloairlines.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository){
        this.flightRepository = flightRepository;
    }

    //CRUD
    //read all
    public List<Flight> getAllFlights(){
        return flightRepository.findAll();
    }

    //read by id
    public Flight getFlightByFlightId(Long flightId){
        return flightRepository.findFlightByFlightId(flightId);
    }

    //create
    public Flight create(Flight flight){
        return flightRepository.save(flight);
    }

    //update
    public Flight update(Long flightId, Flight flight){
        Flight flightToUpdate = getFlightByFlightId(flightId);

        flightToUpdate.setAircraft(flight.getAircraft());
        flightToUpdate.setSeatsNo(flight.getSeatsNo());
        flightToUpdate.setFlightMileage(flight.getFlightMileage());

        return flightRepository.save(flightToUpdate);
    }

    //delete
    public void delete (Long flightId){
        flightRepository.deleteById(flightId);
    }
}
