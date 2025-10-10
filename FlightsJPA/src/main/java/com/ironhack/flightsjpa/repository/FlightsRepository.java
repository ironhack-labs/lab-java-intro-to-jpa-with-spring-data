package com.ironhack.flightsjpa.repository;

import com.ironhack.flightsjpa.model.Flights;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightsRepository extends JpaRepository<Flights, Integer> {
}
