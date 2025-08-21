package com.trishamistrypersonal.calendar;

import com.trishamistrypersonal.calendar.dto.SlotResponse;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SlotResponseTest {

    @Test
    void testSlotResponse() {
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(10, 0);

        SlotResponse slotResponse = new SlotResponse(start, end);

        assertEquals(start, slotResponse.start());
        assertEquals(end, slotResponse.end());
    }
}