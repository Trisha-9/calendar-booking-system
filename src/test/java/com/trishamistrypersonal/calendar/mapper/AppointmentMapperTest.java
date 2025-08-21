package com.trishamistrypersonal.calendar.mapper;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.model.Appointment;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AppointmentMapperTest {

    @Test
    void testToResponse() {
        // Arrange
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

        // Act
        AppointmentResponse response = AppointmentMapper.toResponse(appointment);

        // Assert
        assertEquals("appointment1", response.id());
        assertEquals("owner1", response.ownerId());
        assertNull(response.ownerName()); // Placeholder field
        assertNull(response.ownerEmail()); // Placeholder field
        assertEquals(LocalDate.of(2023, 10, 2), response.date());
        assertEquals(LocalTime.of(9, 0), response.startTime());
        assertEquals(LocalTime.of(10, 0), response.endTime());
        assertEquals("invitee1", response.inviteeId());
        assertNull(response.inviteeName()); // Placeholder field
        assertEquals("invitee@example.com", response.inviteeEmail());
        assertEquals("Meeting notes", response.notes());
    }
}