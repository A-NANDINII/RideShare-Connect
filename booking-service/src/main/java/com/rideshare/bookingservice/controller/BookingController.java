package com.rideshare.bookingservice.controller;

import com.rideshare.bookingservice.entity.Booking;
import com.rideshare.bookingservice.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking book(@RequestParam Long rideId,
                        @RequestParam Long passengerId) {
        return service.bookRide(rideId, passengerId);
    }
}
