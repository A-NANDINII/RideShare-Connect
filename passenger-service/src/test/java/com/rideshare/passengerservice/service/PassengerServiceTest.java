package com.rideshare.passengerservice.service;

import com.rideshare.passengerservice.entity.Passenger;
import com.rideshare.passengerservice.repository.PassengerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PassengerServiceTest {

    @Mock
    private PassengerRepository repository;

    @InjectMocks
    private PassengerService passengerService;

    @Test
    void createPassengerTest() {
        Passenger p = new Passenger();
        p.setName("Rahul");
        p.setEmail("rahul2@test.com");
        p.setRating(4.2);
        p.setBanned(false);

        when(repository.save(p)).thenReturn(p);

        Passenger saved = passengerService.createPassenger(p);

        assertEquals("Rahul", saved.getName());
        verify(repository, times(1)).save(p);
    }

    @Test
    void getPassengerTest() {
        Passenger p = new Passenger();
        when(repository.findById(1L)).thenReturn(Optional.of(p));

        Passenger result = passengerService.getPassenger(1L);

        assertNotNull(result);
    }

    @Test
    void getAllPassengersTest() {
        when(repository.findAll()).thenReturn(List.of(new Passenger()));

        List<Passenger> list = passengerService.getAllPassengers();

        assertEquals(1, list.size());
    }
}
