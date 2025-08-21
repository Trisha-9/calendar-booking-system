package com.trishamistrypersonal.calendar.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalTime;
import java.util.Set;

public record AvailabilityRequest(
        @NotBlank(message = "Owner ID cannot be blank")
        String ownerId,

        @NotEmpty(message = "Days of the week cannot be empty")
        Set<@Pattern(regexp = "MONDAY|TUESDAY|WEDNESDAY|THURSDAY|FRIDAY|SATURDAY|SUNDAY",
                     message = "Invalid day of the week") String> daysOfWeek,

        @NotNull(message = "Start time cannot be null")
        LocalTime startTime,

        @NotNull(message = "End time cannot be null")
        LocalTime endTime,

        @NotBlank(message = "Time zone cannot be blank")
        String timeZone
) {}