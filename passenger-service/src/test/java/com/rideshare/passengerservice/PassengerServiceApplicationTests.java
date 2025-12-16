package com.rideshare.passengerservice;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled("Disabled to avoid loading full application context during unit tests")
class PassengerServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
