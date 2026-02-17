package com.example.countryrouting;

import com.example.countryrouting.exception.CountryNotFoundException;
import com.example.countryrouting.exception.NoRouteFoundException;
import com.example.countryrouting.service.RoutingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RoutingServiceTest {
    @Autowired
    private RoutingService routingService;

    @Test
    void testGetRoute_HappyPath_ShouldReturnRoute() {
        // Given
        String origin = "CZE";
        String destination = "ITA";

        // When
        var result = routingService.getRoute(origin, destination);

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(origin, result.get(0));
        assertEquals(destination, result.get(result.size() - 1));
    }

    @Test
    void testGetRoute_InvalidCountry_ShouldThrowException() {
        // Given
        String origin = "INVALID";
        String destination = "ITA";

        // When & Then
        assertThrows(CountryNotFoundException.class, () -> {
            routingService.getRoute(origin, destination);
        });
    }
}