package com.example.demo.respository;

import com.example.demo.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking, Long> {

    List<FlightBooking> findByCustomerId(Long customerId);

    List<FlightBooking> findByFlightId(Long flightId);

}
