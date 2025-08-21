package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.service.AvailabilityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AvailabilityControllerTest {

    @Mock
    private AvailabilityService availabilityService;

    @InjectMocks
    private AvailabilityController availabilityController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSetAvailability() {
        AvailabilityRequest request = new AvailabilityRequest(
                "owner1", Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0), LocalTime.of(17, 0), "Asia/Kolkata"
        );
        AvailabilityRule mockRule = new AvailabilityRule(
                "1", "owner1", Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0), LocalTime.of(17, 0), "Asia/Kolkata"
        );
        when(availabilityService.upsertAvailability(request)).thenReturn(mockRule);

        ResponseEntity<AvailabilityRule> response = availabilityController.setAvailability(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockRule, response.getBody());
        verify(availabilityService, times(1)).upsertAvailability(request);
    }

    @Test
    void testGetAvailability() {
        String ownerId = "owner1";
        when(availabilityService.getRules(ownerId)).thenReturn(Collections.emptyList());

        ResponseEntity<List<com.trishamistrypersonal.calendar.model.AvailabilityRule>> response = availabilityController.getAvailability(ownerId);
        assertEquals(204, response.getStatusCodeValue());
        verify(availabilityService, times(1)).getRules(ownerId);
    }
}
