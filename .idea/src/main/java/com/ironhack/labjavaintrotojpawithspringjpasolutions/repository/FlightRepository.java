package com.ironhack.labjavaintrotojpawithspringjpasolutions.repository;

import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findFlightByFlightId(Long flightId);
}
