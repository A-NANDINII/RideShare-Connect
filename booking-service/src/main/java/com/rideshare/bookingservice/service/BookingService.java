package com.rideshare.bookingservice.service;

import com.rideshare.bookingservice.entity.Booking;
import com.rideshare.bookingservice.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BookingService {

    private final BookingRepository repository;
    private final RestTemplate restTemplate;

    public BookingService(BookingRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public Booking bookRide(Long rideId, Long passengerId) {

        Boolean allowed = restTemplate.getForObject(
                "http://localhost:6000/feedback-service/safety/check/" + passengerId,
                Boolean.class
        );

        if (Boolean.FALSE.equals(allowed)) {
            throw new RuntimeException("Passenger is not allowed to book");
        }

        Boolean seatUpdated = restTemplate.postForObject(
                "http://localhost:6000/ride-service/rides/" + rideId + "/decrease",
                null,
                Boolean.class
        );

        if (Boolean.FALSE.equals(seatUpdated)) {
            throw new RuntimeException("No seats available");
        }

        Booking booking = new Booking();
        booking.setRideId(rideId);
        booking.setPassengerId(passengerId);
        booking.setStatus("CONFIRMED");

        return repository.save(booking);
    }
}
