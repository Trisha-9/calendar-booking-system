package com.trishamistrypersonal.calendar.mapper;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.model.Appointment;

public class AppointmentMapper {

    /**
     * Converts an Appointment entity to an AppointmentResponse DTO.
     * Fields like ownerName, ownerEmail, inviteeName, and inviteeEmail
     * can be fetched dynamically if needed.
     */
    public static AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getOwnerId(),
                null, // Placeholder for ownerName (fetch dynamically if needed)
                null, // Placeholder for ownerEmail (fetch dynamically if needed)
                appointment.getDate(),
                appointment.getStartTime(),
                appointment.getEndTime(),
                appointment.getInviteeId(),
                null, // Placeholder for inviteeName (fetch dynamically if needed)
                appointment.getInviteeEmail(),
                appointment.getNotes()
        );
    }
}