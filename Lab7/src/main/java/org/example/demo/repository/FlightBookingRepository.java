package com.example.demo.repository;

import com.example.demo.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {

    List<FlightBooking> findByCustomerId(Integer customerId);

    // Extra practice
    List<FlightBooking> findByFlightId(Integer flightId);
}