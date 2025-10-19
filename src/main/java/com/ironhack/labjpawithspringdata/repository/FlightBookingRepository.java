package com.ironhack.labjpawithspringdata.repository;

import com.ironhack.labjpawithspringdata.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking,Integer> {

    List<FlightBooking> findByCustomerId(Integer customerId);
    List<FlightBooking> findByFlightId(Integer flightId);
}
