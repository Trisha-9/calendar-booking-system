package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.repository.AvailabilityRuleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AvailabilityServiceTest {

    private AvailabilityRuleRepository repository;
    private AvailabilityService service;

    @BeforeEach
    void setUp() {
        repository = mock(AvailabilityRuleRepository.class);
        service = new AvailabilityService(repository);
    }

    @Test
    void testUpsertAvailability() {
        AvailabilityRequest request = new AvailabilityRequest(
                "owner1",
                Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0),
                "Asia/Kolkata"
        );

        AvailabilityRule rule = AvailabilityRule.builder()
                .ownerId("owner1")
                .daysOfWeek(Set.of("MONDAY", "TUESDAY"))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .timeZone("Asia/Kolkata")
                .build();

        when(repository.save(any(AvailabilityRule.class))).thenReturn(rule);

        AvailabilityRule result = service.upsertAvailability(request);

        assertEquals("owner1", result.getOwnerId());
        verify(repository, times(1)).deleteAll(anyList());
        verify(repository, times(1)).save(any(AvailabilityRule.class));
    }

    @Test
    void testGetRules() {
        when(repository.findByOwnerId("owner1")).thenReturn(List.of(new AvailabilityRule()));

        List<AvailabilityRule> rules = service.getRules("owner1");

        assertEquals(1, rules.size());
        verify(repository, times(1)).findByOwnerId("owner1");
    }
}