package com.rideshare.rideservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rideshare.rideservice.entity.Ride;
import com.rideshare.rideservice.service.RideService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RideController.class)
class RideControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RideService rideService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateRide() throws Exception {
        Ride ride = new Ride();
        ride.setRideId(1L);
        ride.setSource("Bangalore");
        ride.setDestination("Mysore");
        ride.setDepartureTime(LocalDateTime.now().plusHours(2));
        ride.setAvailableSeats(3);

        Mockito.when(rideService.createRide(Mockito.any(Ride.class)))
                .thenReturn(ride);

        mockMvc.perform(post("/rides")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ride)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.source").value("Bangalore"))
                .andExpect(jsonPath("$.destination").value("Mysore"));
    }

    @Test
    void testGetAllRides() throws Exception {
        Ride ride = new Ride();
        ride.setRideId(1L);
        ride.setSource("Chennai");
        ride.setDestination("Pondicherry");
        ride.setDepartureTime(LocalDateTime.now().plusDays(1));
        ride.setAvailableSeats(2);

        Mockito.when(rideService.getAllRides())
                .thenReturn(List.of(ride));

        mockMvc.perform(get("/rides"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].source").value("Chennai"));
    }

    @Test
    void testGetRideById() throws Exception {
        Ride ride = new Ride();
        ride.setRideId(1L);
        ride.setSource("Delhi");
        ride.setDestination("Agra");
        ride.setDepartureTime(LocalDateTime.now().plusHours(5));
        ride.setAvailableSeats(4);

        Mockito.when(rideService.getRideById(1L))
                .thenReturn(ride);

        mockMvc.perform(get("/rides/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.destination").value("Agra"));
    }
}
