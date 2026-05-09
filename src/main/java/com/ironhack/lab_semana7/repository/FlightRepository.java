package com.ironhack.lab_semana7.repository;

import com.ironhack.lab_semana7.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
}
