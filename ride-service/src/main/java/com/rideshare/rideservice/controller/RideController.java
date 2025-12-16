package com.rideshare.rideservice.controller;

import com.rideshare.rideservice.entity.Ride;
import com.rideshare.rideservice.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping
    public Ride createRide(@Valid @RequestBody Ride ride) {
        return rideService.createRide(ride);
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @GetMapping("/{id}")
    public Ride getRide(@PathVariable Long id) {
        return rideService.getRideById(id);
    }
    @PostMapping("/{id}/decrease")
    public boolean decreaseSeat(@PathVariable Long id) {
        Ride ride = rideService.getRideById(id);
        if (ride == null || ride.getAvailableSeats() <= 0) {
            return false;
        }
        ride.setAvailableSeats(ride.getAvailableSeats() - 1);
        rideService.createRide(ride);
        return true;
    }
    @GetMapping("/available")
    public List<Ride> getAvailableRides(
            @RequestParam(name = "source", required = true) String source
    ) {
        return rideService.getAvailableRidesBySource(source);
    }

}
