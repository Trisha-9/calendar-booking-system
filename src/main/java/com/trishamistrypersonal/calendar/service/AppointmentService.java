package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.AppointmentResponse;
import com.trishamistrypersonal.calendar.dto.BookAppointmentRequest;
import com.trishamistrypersonal.calendar.dto.SlotResponse;
import com.trishamistrypersonal.calendar.model.Appointment;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AvailabilityService availabilityService;
    private final SlotService slotService;
    private final OwnerService ownerService;
    private final InviteeService inviteeService;

    public List<SlotResponse> getAvailableSlots(String ownerId, LocalDate date) {
        List<AvailabilityRule> rules = availabilityService.getRules(ownerId);
        List<Appointment> existing = appointmentRepository.findByOwnerIdAndDate(ownerId, date);
        return slotService.computeSlots(date, rules, existing);
    }

    public AppointmentResponse bookAppointment(BookAppointmentRequest req) {
        var owner = ownerService.getOwnerById(req.ownerId());
        var invitee = inviteeService.getInviteeById(req.inviteeId());

        appointmentRepository.findByOwnerIdAndDateAndStartTime(
                req.ownerId(), req.date(), req.startTime()
        ).ifPresent(a -> {
            throw new RuntimeException("Slot already booked for this owner.");
        });

        appointmentRepository.findByInviteeEmailAndDateAndStartTime(
                invitee.getEmail(), req.date(), req.startTime()
        ).ifPresent(a -> {
            throw new RuntimeException("Invitee already has an appointment at this time with another owner.");
        });

        Appointment appt = Appointment.builder()
                .ownerId(owner.getId())
                .date(req.date())
                .startTime(req.startTime())
                .endTime(req.startTime().plusHours(1))
                .inviteeId(invitee.getId())
                .inviteeEmail(invitee.getEmail())
                .notes(req.description())
                .build();

        Appointment saved = appointmentRepository.save(appt);

        return new AppointmentResponse(
                saved.getId(),
                saved.getOwnerId(),
                owner.getName(), // Fetch ownerName
                owner.getEmail(), // Fetch ownerEmail
                saved.getDate(),
                saved.getStartTime(),
                saved.getEndTime(),
                saved.getInviteeId(),
                invitee.getName(), // Fetch inviteeName
                saved.getInviteeEmail(),
                saved.getNotes()
        );
    }

    public List<AppointmentResponse> getUpcomingAppointments(String ownerId) {
        List<Appointment> appointments = appointmentRepository
                .findByOwnerIdAndDateGreaterThanEqualOrderByDateAscStartTimeAsc(ownerId, LocalDate.now());

        return appointments.stream()
                .map(a -> {
                    var owner = ownerService.getOwnerById(a.getOwnerId());
                    var invitee = inviteeService.getInviteeById(a.getInviteeId());
                    return new AppointmentResponse(
                            a.getId(),
                            a.getOwnerId(),
                            owner.getName(), // Fetch ownerName
                            owner.getEmail(), // Fetch ownerEmail
                            a.getDate(),
                            a.getStartTime(),
                            a.getEndTime(),
                            a.getInviteeId(),
                            invitee.getName(), // Fetch inviteeName
                            a.getInviteeEmail(),
                            a.getNotes()
                    );
                })
                .collect(Collectors.toList());
    }
}