
package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Booking;
import com.example.demo.repository.BookingRepository;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class BookingController {

    @Autowired
    private BookingRepository repository;

    @PostMapping("/booking")
    public String saveBooking(@RequestBody Booking booking) {
        repository.save(booking);
        return "🎉 Booking Confirmed Successfully!";
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return repository.findAll();
    }
}