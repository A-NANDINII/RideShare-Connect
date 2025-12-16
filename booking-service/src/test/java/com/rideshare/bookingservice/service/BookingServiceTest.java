package com.rideshare.bookingservice.service;

import com.rideshare.bookingservice.entity.Booking;
import com.rideshare.bookingservice.repository.BookingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void bookRide_success() {
        when(restTemplate.getForObject(anyString(), eq(Boolean.class)))
                .thenReturn(true);
        when(restTemplate.postForObject(anyString(), isNull(), eq(Boolean.class)))
                .thenReturn(true);
        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(i -> i.getArgument(0));

        Booking booking = bookingService.bookRide(1L, 2L);

        assertEquals("CONFIRMED", booking.getStatus());
    }

    @Test
    void bookRide_passengerBlocked() {
        when(restTemplate.getForObject(anyString(), eq(Boolean.class)))
                .thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> bookingService.bookRide(1L, 1L));

        assertEquals("Passenger is not allowed to book", ex.getMessage());
    }

    @Test
    void bookRide_noSeatsAvailable() {
        when(restTemplate.getForObject(anyString(), eq(Boolean.class)))
                .thenReturn(true);
        when(restTemplate.postForObject(anyString(), isNull(), eq(Boolean.class)))
                .thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> bookingService.bookRide(1L, 1L));

        assertEquals("No seats available", ex.getMessage());
    }
}
