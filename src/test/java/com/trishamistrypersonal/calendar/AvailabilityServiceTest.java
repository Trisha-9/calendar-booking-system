package com.trishamistrypersonal.calendar;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.repository.AvailabilityRuleRepository;
import com.trishamistrypersonal.calendar.service.AvailabilityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AvailabilityServiceTest {

    @Mock
    private AvailabilityRuleRepository repository;

    @InjectMocks
    private AvailabilityService availabilityService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUpsertAvailability() {
        // Arrange
        AvailabilityRequest request = new AvailabilityRequest(
                "owner1",
                Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0),
                "Asia/Kolkata"
        );

        AvailabilityRule savedRule = AvailabilityRule.builder()
                .id("rule1")
                .ownerId("owner1")
                .daysOfWeek(Set.of("MONDAY", "TUESDAY"))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .timeZone("Asia/Kolkata")
                .build();

        when(repository.save(any(AvailabilityRule.class))).thenReturn(savedRule);

        // Act
        AvailabilityRule result = availabilityService.upsertAvailability(request);

        // Assert
        verify(repository, times(1)).deleteAll(anyList());
        verify(repository, times(1)).save(any(AvailabilityRule.class));
        assertEquals("owner1", result.getOwnerId());
        assertEquals(Set.of("MONDAY", "TUESDAY"), result.getDaysOfWeek());
    }

    @Test
    void testGetRules() {
        // Arrange
        AvailabilityRule rule = AvailabilityRule.builder()
                .id("rule1")
                .ownerId("owner1")
                .daysOfWeek(Set.of("MONDAY"))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .timeZone("Asia/Kolkata")
                .build();

        when(repository.findByOwnerId("owner1")).thenReturn(List.of(rule));

        // Act
        List<AvailabilityRule> rules = availabilityService.getRules("owner1");

        // Assert
        assertEquals(1, rules.size());
        assertEquals("owner1", rules.get(0).getOwnerId());
    }
}