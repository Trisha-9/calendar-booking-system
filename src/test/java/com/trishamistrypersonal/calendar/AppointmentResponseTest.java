package com.trishamistrypersonal.calendar;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse; // Add this import
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppointmentResponseTest {

    @Test
    void testAppointmentResponse() {
        AppointmentResponse response = new AppointmentResponse(
                "1",
                "owner1",
                "Owner Name",
                "owner@example.com",
                LocalDate.of(2025, 8, 29),
                LocalTime.of(12, 0),
                LocalTime.of(13, 0),
                "invitee1",
                "Invitee Name",
                "invitee@example.com",
                "Test notes"
        );

        assertEquals("1", response.id());
        assertEquals("owner1", response.ownerId());
        assertEquals("Owner Name", response.ownerName());
        assertEquals("owner@example.com", response.ownerEmail());
        assertEquals(LocalDate.of(2025, 8, 29), response.date());
        assertEquals(LocalTime.of(12, 0), response.startTime());
        assertEquals(LocalTime.of(13, 0), response.endTime());
        assertEquals("invitee1", response.inviteeId());
        assertEquals("Invitee Name", response.inviteeName());
        assertEquals("invitee@example.com", response.inviteeEmail());
        assertEquals("Test notes", response.notes());
    }
}