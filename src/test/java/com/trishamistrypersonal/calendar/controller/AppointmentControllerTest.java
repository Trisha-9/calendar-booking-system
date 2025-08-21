package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.dto.BookAppointmentRequest;
import com.trishamistrypersonal.calendar.service.AppointmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentControllerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentController appointmentController;

    @BeforeEach
    void setUp() {
        // No need for MockitoAnnotations.initMocks(), handled by @ExtendWith
    }

    @Test
    void testGetAvailableSlots() {
        String ownerId = "owner1";
        LocalDate date = LocalDate.of(2025, 8, 29);
        when(appointmentService.getAvailableSlots(ownerId, date)).thenReturn(Collections.emptyList());

        ResponseEntity<List<com.trishamistrypersonal.calendar.dto.SlotResponse>> response = appointmentController.getAvailableSlots(ownerId, date);
        assertEquals(204, response.getStatusCodeValue());
        verify(appointmentService, times(1)).getAvailableSlots(ownerId, date);
    }

    @Test
    void testBookAppointment() {
        BookAppointmentRequest request = new BookAppointmentRequest(
                "owner1", "invitee1", LocalDate.of(2025, 8, 29),
                LocalTime.of(12, 0), "invitee@example.com", "Test appointment"
        );
        AppointmentResponse mockResponse = new AppointmentResponse(
                "1", "owner1", "Owner Name", "owner@example.com",
                LocalDate.of(2025, 8, 29), LocalTime.of(12, 0),
                LocalTime.of(13, 0), "invitee1", "Invitee Name",
                "invitee@example.com", "Test appointment"
        );
        when(appointmentService.bookAppointment(request)).thenReturn(mockResponse);

        ResponseEntity<AppointmentResponse> response = appointmentController.bookAppointment(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockResponse, response.getBody());
        verify(appointmentService, times(1)).bookAppointment(request);
    }

    @Test
    void testGetUpcomingAppointments() {
        String ownerId = "owner1";
        when(appointmentService.getUpcomingAppointments(ownerId)).thenReturn(Collections.emptyList());

        ResponseEntity<List<com.trishamistrypersonal.calendar.dto.AppointmentResponse>> response = appointmentController.getUpcomingAppointments(ownerId);
        assertEquals(204, response.getStatusCodeValue());
        verify(appointmentService, times(1)).getUpcomingAppointments(ownerId);
    }
}
