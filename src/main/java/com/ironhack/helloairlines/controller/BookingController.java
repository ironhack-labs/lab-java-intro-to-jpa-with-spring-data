package com.ironhack.helloairlines.controller;

import com.ironhack.helloairlines.model.Booking;
import com.ironhack.helloairlines.model.Flight;
import com.ironhack.helloairlines.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    //CRUD
    //read
    @GetMapping("/bookings")
    public List<Booking> getAllBookings(){
        return bookingService.getAllBookings();
    }

    @GetMapping("/bookings/{id}")
    public Booking getBookingById(@PathVariable Long id){
        return bookingService.getBookingById(id);
    }

    //create
    @PostMapping("/bookings")
    public Booking create(@RequestBody Booking booking){
        return bookingService.create(booking);
    }

    //update
    @PutMapping("/bookings/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking booking){
        return bookingService.update(id, booking);
    }

    //delete
    @DeleteMapping("/bookings/delete/{id}")
    public void delete (@PathVariable Long id){
        bookingService.delete(id);
    }

    //derived query methods
    @GetMapping("/bookings/by-flight/{flightId}")
    public List<Booking> findBookingsByFlightId(@PathVariable int flightId){
        return bookingService.findBookingsByFlightId(flightId);
    }

    @GetMapping("/bookings/by-customer/{customerId}")
    public List<Booking> findBookingsByCustomerId(@PathVariable int customerId){
        return bookingService.findBookingsByCustomerId(customerId);
    }

}
