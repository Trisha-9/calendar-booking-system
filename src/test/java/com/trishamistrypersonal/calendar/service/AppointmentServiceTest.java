package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.dto.BookAppointmentRequest;
import com.trishamistrypersonal.calendar.dto.SlotResponse;
import com.trishamistrypersonal.calendar.model.Appointment;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.model.Invitee;
import com.trishamistrypersonal.calendar.model.Owner;
import com.trishamistrypersonal.calendar.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AppointmentServiceTest {

    private AppointmentRepository appointmentRepository;
    private AvailabilityService availabilityService;
    private SlotService slotService;
    private OwnerService ownerService;
    private InviteeService inviteeService;
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp() {
        appointmentRepository = mock(AppointmentRepository.class);
        availabilityService = mock(AvailabilityService.class);
        slotService = mock(SlotService.class);
        ownerService = mock(OwnerService.class);
        inviteeService = mock(InviteeService.class);

        appointmentService = new AppointmentService(
                appointmentRepository,
                availabilityService,
                slotService,
                ownerService,
                inviteeService
        );
    }

    @Test
    void testGetAvailableSlots() {
        String ownerId = "owner1";
        LocalDate date = LocalDate.of(2023, 10, 2);

        List<AvailabilityRule> rules = List.of(
                AvailabilityRule.builder()
                        .ownerId(ownerId)
                        .daysOfWeek(Set.of("MONDAY"))
                        .startTime(LocalTime.of(9, 0))
                        .endTime(LocalTime.of(17, 0))
                        .timeZone("Asia/Kolkata")
                        .build()
        );

        List<Appointment> existingAppointments = List.of(
                Appointment.builder()
                        .ownerId(ownerId)
                        .date(date)
                        .startTime(LocalTime.of(10, 0))
                        .endTime(LocalTime.of(11, 0))
                        .build()
        );

        List<SlotResponse> expectedSlots = List.of(
                new SlotResponse(LocalTime.of(9, 0), LocalTime.of(10, 0)),
                new SlotResponse(LocalTime.of(11, 0), LocalTime.of(12, 0))
        );

        when(availabilityService.getRules(ownerId)).thenReturn(rules);
        when(appointmentRepository.findByOwnerIdAndDate(ownerId, date)).thenReturn(existingAppointments);
        when(slotService.computeSlots(date, rules, existingAppointments)).thenReturn(expectedSlots);

        List<SlotResponse> slots = appointmentService.getAvailableSlots(ownerId, date);

        assertEquals(expectedSlots, slots);
        verify(availabilityService, times(1)).getRules(ownerId);
        verify(appointmentRepository, times(1)).findByOwnerIdAndDate(ownerId, date);
        verify(slotService, times(1)).computeSlots(date, rules, existingAppointments);
    }

    @Test
    void testBookAppointment() {
        BookAppointmentRequest request = new BookAppointmentRequest(
                "owner1",
                "invitee1",
                LocalDate.of(2023, 10, 2),
                LocalTime.of(9, 0),
                "invitee@example.com",
                "Test description"
        );

        Owner owner = Owner.builder()
                .id("owner1")
                .name("Owner Name")
                .email("owner@example.com")
                .build();

        Invitee invitee = Invitee.builder()
                .id("invitee1")
                .name("Invitee Name")
                .email("invitee@example.com")
                .build();

        Appointment savedAppointment = Appointment.builder()
                .id("appointment1")
                .ownerId("owner1")
                .date(request.date())
                .startTime(request.startTime())
                .endTime(request.startTime().plusHours(1))
                .inviteeId("invitee1")
                .inviteeEmail("invitee@example.com")
                .notes(request.description())
                .build();

        when(ownerService.getOwnerById(request.ownerId())).thenReturn(owner);
        when(inviteeService.getInviteeById(request.inviteeId())).thenReturn(invitee);
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(savedAppointment);

        AppointmentResponse response = appointmentService.bookAppointment(request);

        assertNotNull(response);
        assertEquals("appointment1", response.id());
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    @Test
    void testGetUpcomingAppointments() {
        String ownerId = "owner1";

        Appointment appointment = Appointment.builder()
                .id("appointment1")
                .ownerId(ownerId)
                .date(LocalDate.now().plusDays(1))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(10, 0))
                .inviteeId("invitee1")
                .inviteeEmail("invitee@example.com")
                .notes("Test appointment")
                .build();

        Owner owner = Owner.builder()
                .id(ownerId)
                .name("Owner Name")
                .email("owner@example.com")
                .build();

        Invitee invitee = Invitee.builder()
                .id("invitee1")
                .name("Invitee Name")
                .email("invitee@example.com")
                .build();

        when(appointmentRepository.findByOwnerIdAndDateGreaterThanEqualOrderByDateAscStartTimeAsc(eq(ownerId), any(LocalDate.class)))
                .thenReturn(List.of(appointment));
        when(ownerService.getOwnerById(ownerId)).thenReturn(owner);
        when(inviteeService.getInviteeById("invitee1")).thenReturn(invitee);

        List<AppointmentResponse> responses = appointmentService.getUpcomingAppointments(ownerId);

        assertEquals(1, responses.size());
        assertEquals("appointment1", responses.get(0).id());
        verify(appointmentRepository, times(1))
                .findByOwnerIdAndDateGreaterThanEqualOrderByDateAscStartTimeAsc(eq(ownerId), any(LocalDate.class));
    }

    @Test
    void testDeleteAppointment() {
        String ownerId = "owner1";
        String inviteeId = "invitee1";
        LocalDate date = LocalDate.of(2023, 10, 2);
        LocalTime startTime = LocalTime.of(9, 0);

        Appointment appointment = Appointment.builder()
                .id("appointment1")
                .ownerId(ownerId)
                .inviteeId(inviteeId)
                .date(date)
                .startTime(startTime)
                .build();

        when(appointmentRepository.findByOwnerIdAndDateAndStartTime(ownerId, date, startTime))
                .thenReturn(Optional.of(appointment));

        appointmentService.deleteAppointment(ownerId, inviteeId, date, startTime);

        verify(appointmentRepository, times(1)).delete(appointment);
    }
}