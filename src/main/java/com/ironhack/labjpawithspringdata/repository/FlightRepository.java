package com.ironhack.labjpawithspringdata.repository;

import com.ironhack.labjpawithspringdata.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight,Integer> {
}
