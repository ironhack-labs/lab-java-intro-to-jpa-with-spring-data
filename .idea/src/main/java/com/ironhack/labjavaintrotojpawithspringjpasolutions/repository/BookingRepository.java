package com.ironhack.labjavaintrotojpawithspringjpasolutions.repository;

import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByCustomerId(long ID);
}
