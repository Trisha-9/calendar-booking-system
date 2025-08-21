package com.trishamistrypersonal.calendar.dto;

import java.time.LocalTime;

public record SlotResponse(
        LocalTime start,
        LocalTime end
) {}

