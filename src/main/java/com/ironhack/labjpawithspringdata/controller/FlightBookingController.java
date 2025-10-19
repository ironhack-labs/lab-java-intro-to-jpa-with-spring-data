package com.ironhack.labjpawithspringdata.controller;

import com.ironhack.labjpawithspringdata.model.FlightBooking;
import com.ironhack.labjpawithspringdata.service.FlightBookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flightbooking")
public class FlightBookingController {

    private final FlightBookingService flightBookingService;

    public FlightBookingController(FlightBookingService flightBookingService) {
        this.flightBookingService = flightBookingService;
    }

    @GetMapping
    public List<FlightBooking> getAllFlightBookings() {
        return flightBookingService.getAllFlightBooking();
    }

    @GetMapping("/flightId")
    public List<FlightBooking> findBookingByFlightId(@RequestParam int flightId) {
        return flightBookingService.findByFlightId(flightId);
    }

    @GetMapping("/customerId")
    public List<FlightBooking> findBookingByCustomerId(@RequestParam int customerId) {
        return flightBookingService.findByCustomerId(customerId);
    }

}
