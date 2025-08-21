package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.SlotResponse;
import com.trishamistrypersonal.calendar.model.Appointment;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SlotServiceTest {

    private SlotService service;

    @BeforeEach
    void setUp() {
        service = new SlotService();
    }

    @Test
    void testComputeSlots() {
        AvailabilityRule rule = AvailabilityRule.builder()
                .ownerId("owner1")
                .daysOfWeek(Set.of("MONDAY"))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(12, 0))
                .timeZone("Asia/Kolkata")
                .build();

        Appointment appointment = Appointment.builder()
                .startTime(LocalTime.of(10, 0))
                .endTime(LocalTime.of(11, 0))
                .build();

        List<SlotResponse> slots = service.computeSlots(
                LocalDate.of(2023, 10, 2), // Monday
                List.of(rule),
                List.of(appointment)
        );

        assertEquals(2, slots.size());
        assertEquals(LocalTime.of(9, 0), slots.get(0).start());
        assertEquals(LocalTime.of(11, 0), slots.get(1).start());
    }
}