package com.week7.WK7task.Repositories;

import com.week7.WK7task.Model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Integer> {

    List<Flight> findByFlightNumber(Integer flightNumber);

}
