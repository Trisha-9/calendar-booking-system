package com.trishamistrypersonal.calendar.model;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AvailabilityRuleTest {

    @Test
    void testAvailabilityRuleBuilder() {
        AvailabilityRule rule = AvailabilityRule.builder()
                .id("rule1")
                .ownerId("owner1")
                .daysOfWeek(Set.of("MONDAY", "TUESDAY"))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .timeZone("Asia/Kolkata")
                .build();

        assertEquals("rule1", rule.getId());
        assertEquals("owner1", rule.getOwnerId());
        assertEquals(Set.of("MONDAY", "TUESDAY"), rule.getDaysOfWeek());
        assertEquals(LocalTime.of(9, 0), rule.getStartTime());
        assertEquals(LocalTime.of(17, 0), rule.getEndTime());
        assertEquals("Asia/Kolkata", rule.getTimeZone());
    }
}