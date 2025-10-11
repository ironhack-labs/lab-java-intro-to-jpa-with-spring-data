package com.ironhack.labjavajpaspringsolutions.repository;

import com.ironhack.labjavajpaspringsolutions.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight,Integer> {
}
