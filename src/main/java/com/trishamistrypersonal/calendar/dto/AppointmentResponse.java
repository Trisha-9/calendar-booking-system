package com.trishamistrypersonal.calendar.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentResponse(
        String id,
        String ownerId,
        String ownerName,
        String ownerEmail,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime,
        String inviteeId,
        String inviteeName,
        String inviteeEmail,
        String notes
) {}