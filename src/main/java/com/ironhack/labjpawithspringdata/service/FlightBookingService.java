package com.ironhack.labjpawithspringdata.service;

import com.ironhack.labjpawithspringdata.model.FlightBooking;
import com.ironhack.labjpawithspringdata.repository.FlightBookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightBookingService {

    private final FlightBookingRepository flightBookingRepository;

    public FlightBookingService(FlightBookingRepository flightBookingRepository) {
        this.flightBookingRepository = flightBookingRepository;
    }

    public List<FlightBooking> getAllFlightBooking() {
        return flightBookingRepository.findAll();
    }

    public FlightBooking create(FlightBooking flightBooking) {
        return flightBookingRepository.save(flightBooking);
    }

    public List<FlightBooking> findByCustomerId(Integer customerId) {
        return flightBookingRepository.findByCustomerId(customerId);
    }

    public List<FlightBooking> findByFlightId(Integer flightId) {
        return flightBookingRepository.findByFlightId(flightId);
    }
}
