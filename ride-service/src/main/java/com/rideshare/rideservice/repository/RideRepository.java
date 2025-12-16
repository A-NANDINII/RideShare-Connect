package com.rideshare.rideservice.repository;

import com.rideshare.rideservice.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findBySourceIgnoreCaseAndAvailableSeatsGreaterThan(
            String source, int seats
    );
}
