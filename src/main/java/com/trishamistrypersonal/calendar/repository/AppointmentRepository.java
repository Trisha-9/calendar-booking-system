package com.trishamistrypersonal.calendar.repository;

import com.trishamistrypersonal.calendar.model.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends MongoRepository<Appointment, String> {

    // Find all appointments for an owner on a given date
    List<Appointment> findByOwnerIdAndDate(String ownerId, LocalDate date);

    // Find all future appointments for an owner (sorted)
    List<Appointment> findByOwnerIdAndDateGreaterThanEqualOrderByDateAscStartTimeAsc(
            String ownerId,
            LocalDate fromDate
    );

    // Find a specific appointment for an owner at a given date/time
    Optional<Appointment> findByOwnerIdAndDateAndStartTime(
            String ownerId,
            LocalDate date,
            LocalTime startTime
    );

    // Check if an invitee already has an appointment (any owner) in that slot
    Optional<Appointment> findByInviteeEmailAndDateAndStartTime(
            String inviteeEmail,
            LocalDate date,
            LocalTime startTime
    );
}