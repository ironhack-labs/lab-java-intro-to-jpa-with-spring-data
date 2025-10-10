package com.ironhack.helloairlines.controller;

import com.ironhack.helloairlines.model.Flight;
import com.ironhack.helloairlines.service.FlightService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FlightController {
    private final FlightService flightService;

    public FlightController(FlightService flightService){
        this.flightService = flightService;
    }

    //CRUD
    //read
    @GetMapping("/flights")
    public List<Flight> getAllFlights(){
        return flightService.getAllFlights();
    }

    @GetMapping("/flights/{flightId}")
    public Flight getFlightByFlightId(@PathVariable Long flightId){
        return flightService.getFlightByFlightId(flightId);
    }

    //create
    @PostMapping("/flights")
    public Flight create(@RequestBody Flight flight){
        return flightService.create(flight);
    }

    //update
    @PutMapping("/flights/{flightId}")
    public Flight update(@PathVariable Long flightId, @RequestBody Flight flight){
        return flightService.update(flightId, flight);
    }

    //delete
    @DeleteMapping("/flights/delete/{flightId}")
    public void delete (@PathVariable Long flightId){
        flightService.delete(flightId);
    }
}
