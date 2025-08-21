package com.trishamistrypersonal.calendar.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;

public record BookAppointmentRequest(
        @NotBlank(message = "Owner ID cannot be blank")
        String ownerId,

        @NotBlank(message = "Invitee ID cannot be blank")
        String inviteeId,

        @NotNull(message = "Date cannot be null")
        @FutureOrPresent(message = "Date must be in the future or present")
        LocalDate date,

        @NotNull(message = "Start time cannot be null")
        LocalTime startTime,

        @Email(message = "Invitee email must be valid")
        String inviteeEmail,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description
) {}