package com.trishamistrypersonal.calendar.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;

@Document("appointment")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@CompoundIndexes({
        // Prevent double booking for the same owner at the same slot
        @CompoundIndex(name = "owner_date_start_idx", def = "{ownerId:1, date:1, startTime:1}", unique = true),
        // Prevent invitee booking two owners at the same slot
        @CompoundIndex(name = "invitee_date_start_idx", def = "{inviteeEmail:1, date:1, startTime:1}", unique = true)
})
public class Appointment {

    @Id
    private String id;

    private String ownerId;      // Owner’s unique ID

    private LocalDate date;      // Appointment date
    private LocalTime startTime; // Slot start time
    private LocalTime endTime;   // Slot end time

    private String inviteeId;// Invitee’s unique ID
    private String inviteeEmail; // Invitee's email for quick lookup

    private String notes;        // Additional notes for the appointment
}