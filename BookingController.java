
package com.crud.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.crud.project.entity.Booking;
import com.crud.project.services.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    BookingService bookingService;

    // book tickets
    @PostMapping("/book")
    public ResponseEntity<?> bookTickets(@RequestBody Booking booking) {

        try {
            Booking savedBooking = bookingService.saveBooking(booking);
            return ResponseEntity.ok(savedBooking);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // get booking by id
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable int id) {
        return bookingService.getBookingById(id);
    }

    // get user bookings
    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable int userId) {
        return bookingService.getBookingsByUser(userId);
    }

    // cancel booking
    @PutMapping("/cancel/{id}")
    public Booking cancelBooking(@PathVariable int id) {
        return bookingService.cancelBooking(id);
    }
}
