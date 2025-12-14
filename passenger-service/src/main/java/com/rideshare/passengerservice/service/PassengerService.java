package com.rideshare.passengerservice.service;

import com.rideshare.passengerservice.entity.Passenger;
import com.rideshare.passengerservice.repository.PassengerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService {

    private final PassengerRepository repository;

    public PassengerService(PassengerRepository repository) {
        this.repository = repository;
    }

    public Passenger createPassenger(Passenger passenger) {
        return repository.save(passenger);
    }

    public Passenger getPassenger(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Passenger> getAllPassengers() {
        return repository.findAll();
    }
}
