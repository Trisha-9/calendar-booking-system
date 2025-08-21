package com.trishamistrypersonal.calendar.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalTime;
import java.util.Set;

@Document("availabilityRule")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityRule {

    @Id
    private String id;

    private String ownerId;      // Calendar owner’s unique ID
    private Set<String> daysOfWeek; // Days of the week (e.g., ["MONDAY", "TUESDAY"])
    private LocalTime startTime; // Start of availability window (e.g., 10:00)
    private LocalTime endTime;   // End of availability window (e.g., 17:00)

    private String timeZone;     // IANA time zone (e.g., "Asia/Kolkata")
}