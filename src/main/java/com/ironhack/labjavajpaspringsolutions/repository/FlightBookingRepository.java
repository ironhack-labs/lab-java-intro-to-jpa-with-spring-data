package com.ironhack.labjavajpaspringsolutions.repository;

import com.ironhack.labjavajpaspringsolutions.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightBookingRepository extends JpaRepository<FlightBooking,Integer> {
    List<FlightBooking> findAllByCustomerId(Integer customerId);
    List<FlightBooking> findAllByFlightId(Integer flightId);
}
