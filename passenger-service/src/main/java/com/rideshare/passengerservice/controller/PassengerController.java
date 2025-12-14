package com.rideshare.passengerservice.controller;

import com.rideshare.passengerservice.entity.Passenger;
import com.rideshare.passengerservice.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passengers")
public class PassengerController {

    private final PassengerService service;

    public PassengerController(PassengerService service) {
        this.service = service;
    }

    @PostMapping
    public Passenger create(@Valid @RequestBody Passenger passenger) {
        return service.createPassenger(passenger);
    }

    @GetMapping("/{id}")
    public Passenger getById(@PathVariable Long id) {
        return service.getPassenger(id);
    }

    @GetMapping
    public List<Passenger> getAll() {
        return service.getAllPassengers();
    }
}
