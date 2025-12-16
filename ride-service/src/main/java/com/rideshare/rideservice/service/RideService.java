package com.rideshare.rideservice.service;

import com.rideshare.rideservice.entity.Ride;
import com.rideshare.rideservice.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride createRide(Ride ride) {
        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride getRideById(Long id) {
        return rideRepository.findById(id).orElse(null);
    }
    public List<Ride> getAvailableRidesBySource(String source) {
        return rideRepository.findBySourceIgnoreCaseAndAvailableSeatsGreaterThan(source, 0);
    }
}
