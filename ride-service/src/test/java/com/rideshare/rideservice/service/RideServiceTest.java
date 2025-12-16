package com.rideshare.rideservice.service;

import com.rideshare.rideservice.entity.Ride;
import com.rideshare.rideservice.repository.RideRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class RideServiceTest {

    @Mock
    private RideRepository rideRepository;

    @InjectMocks
    private RideService rideService;

    @Test
    void testCreateRide() {
        Ride ride = new Ride();
        ride.setSource("Hyderabad");
        ride.setDestination("Vijayawada");
        ride.setDepartureTime(LocalDateTime.now().plusHours(6));
        ride.setAvailableSeats(3);

        Mockito.when(rideRepository.save(ride))
                .thenReturn(ride);

        Ride savedRide = rideService.createRide(ride);

        assertNotNull(savedRide);
        assertEquals("Hyderabad", savedRide.getSource());
    }

    @Test
    void testGetAllRides() {
        Ride ride = new Ride();
        ride.setSource("Pune");
        ride.setDestination("Mumbai");
        ride.setDepartureTime(LocalDateTime.now().plusHours(1));
        ride.setAvailableSeats(1);

        Mockito.when(rideRepository.findAll())
                .thenReturn(List.of(ride));

        List<Ride> rides = rideService.getAllRides();

        assertEquals(1, rides.size());
    }

    @Test
    void testGetRideById() {
        Ride ride = new Ride();
        ride.setRideId(10L);
        ride.setSource("Kochi");
        ride.setDestination("Trivandrum");
        ride.setDepartureTime(LocalDateTime.now().plusHours(3));
        ride.setAvailableSeats(2);

        Mockito.when(rideRepository.findById(10L))
                .thenReturn(Optional.of(ride));

        Ride found = rideService.getRideById(10L);

        assertNotNull(found);
        assertEquals("Kochi", found.getSource());
    }
}
