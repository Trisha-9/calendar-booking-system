package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.dto.BookAppointmentRequest;
import com.trishamistrypersonal.calendar.dto.SlotResponse;
import com.trishamistrypersonal.calendar.service.AppointmentService;
import com.trishamistrypersonal.calendar.service.AvailabilityService;
import com.trishamistrypersonal.calendar.service.SlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final AvailabilityService availabilityService;
    private final SlotService slotService;



    /**
     * Search available slots for a specific owner on a given date.
     */
    @GetMapping("/available")
    public ResponseEntity<List<SlotResponse>> getAvailableSlots(
            @RequestParam String ownerId,
            @RequestParam LocalDate date) {

        List<SlotResponse> slots = appointmentService.getAvailableSlots(ownerId, date);
        if (slots.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(slots);
    }

    /**
     * Book an appointment for an owner by an invitee.
     * Includes cross-owner restriction: invitee can't book overlapping slots with different owners.
     */
    @PostMapping
    public ResponseEntity<AppointmentResponse> bookAppointment(@Valid @RequestBody BookAppointmentRequest request) {
        return ResponseEntity.ok(appointmentService.bookAppointment(request));
    }

    /**
     * List all upcoming appointments for an owner.
     */
    @GetMapping("/upcoming/{ownerId}")
    public ResponseEntity<List<AppointmentResponse>> getUpcomingAppointments(@PathVariable String ownerId) {
        List<AppointmentResponse> appointments = appointmentService.getUpcomingAppointments(ownerId);
        if (appointments.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(appointments);
    }
}