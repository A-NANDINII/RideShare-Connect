package com.rideshare.passengerservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rideshare.passengerservice.entity.Passenger;
import com.rideshare.passengerservice.service.PassengerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PassengerController.class)
class PassengerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PassengerService passengerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createPassenger() throws Exception {
        Passenger passenger = new Passenger();
        passenger.setName("Anita");
        passenger.setEmail("anita@test.com");
        passenger.setRating(4.5);
        passenger.setBanned(false);

        when(passengerService.createPassenger(any(Passenger.class)))
                .thenReturn(passenger);

        mockMvc.perform(post("/passengers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(passenger)))
                .andExpect(status().isOk());
    }

    @Test
    void getAllPassengers() throws Exception {
        mockMvc.perform(get("/passengers"))
                .andExpect(status().isOk());
    }
}
