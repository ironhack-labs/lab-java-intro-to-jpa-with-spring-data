package com.ironhack.helloairlines.service;

import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    //CRUD
    //read all
    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }

    //read by id
    public Booking getBookingById(Long id){
        return bookingRepository.findBookingById(id);
    }

    //create
    public Booking create(Booking booking){
        return bookingRepository.save(booking);
    }

    //update
    public Booking update(Long id, Booking booking){
        Booking bookingToUpdate = getBookingById(id);

        bookingToUpdate.setCustomerId(booking.getCustomerId());
        bookingToUpdate.setFlightId(booking.getFlightId());

        return bookingRepository.save(bookingToUpdate);
    }

    //delete
    public void delete (Long id){
        bookingRepository.deleteById(id);
    }

    //derived query methods
    public List<Booking> findBookingsByFlightId(int flightId){
        return bookingRepository.findBookingsByFlightId(flightId);
    }

    public List<Booking> findBookingsByCustomerId(int customerId){
        return bookingRepository.findBookingsByCustomerId(customerId);
    }
}
