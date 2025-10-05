package com.ironhack.lab7.Repository;

import com.ironhack.lab7.Model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
}
