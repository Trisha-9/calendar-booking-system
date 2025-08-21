package com.trishamistrypersonal.calendar.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppointmentTest {

    @Test
    void testAppointmentBuilder() {
        Appointment appointment = Appointment.builder()
                .id("appointment1")
                .ownerId("owner1")
                .date(LocalDate.of(2023, 10, 2))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(10, 0))
                .inviteeId("invitee1")
                .inviteeEmail("invitee@example.com")
                .notes("Meeting notes")
                .build();

        assertEquals("appointment1", appointment.getId());
        assertEquals("owner1", appointment.getOwnerId());
        assertEquals(LocalDate.of(2023, 10, 2), appointment.getDate());
        assertEquals(LocalTime.of(9, 0), appointment.getStartTime());
        assertEquals(LocalTime.of(10, 0), appointment.getEndTime());
        assertEquals("invitee1", appointment.getInviteeId());
        assertEquals("invitee@example.com", appointment.getInviteeEmail());
        assertEquals("Meeting notes", appointment.getNotes());
    }
}