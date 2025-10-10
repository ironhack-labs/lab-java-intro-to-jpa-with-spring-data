package com.ironhack.helloairlines.repository;

import com.ironhack.helloairlines.model.Customer;
import com.ironhack.helloairlines.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    Flight findFlightByFlightId(Long flightId);
}
