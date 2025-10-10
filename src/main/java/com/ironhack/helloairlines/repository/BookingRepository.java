package com.ironhack.helloairlines.repository;

import com.ironhack.helloairlines.model.Booking;


import com.ironhack.helloairlines.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Booking findBookingById(Long id);

    //derived query methods
    List<Booking> findBookingsByFlightId(int flightId);
    List<Booking> findBookingsByCustomerId(int customerId);
}
