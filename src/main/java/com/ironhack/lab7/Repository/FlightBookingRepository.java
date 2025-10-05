package com.ironhack.lab7.Repository;

import com.ironhack.lab7.Model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {
    List<FlightBooking> findByCustomerId(Integer customerId);
    List<FlightBooking> findByFlightId(Integer flightId);
}
