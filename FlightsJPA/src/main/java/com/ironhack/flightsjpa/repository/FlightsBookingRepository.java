package com.ironhack.flightsjpa.repository;

import com.ironhack.flightsjpa.model.FlightsBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightsBookingRepository extends JpaRepository<FlightsBooking, Integer> {

    List<FlightsBooking> findByCustomerId(Integer customerId);

    List<FlightsBooking> findFlightsBookingsByFlightId(Integer flightId);
}
