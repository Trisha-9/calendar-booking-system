package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.SlotResponse;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.model.Appointment;
import org.springframework.stereotype.Service;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SlotService {

    public List<SlotResponse> computeSlots(LocalDate date,
                                           List<AvailabilityRule> rules,
                                           List<Appointment> existing) {
        if (rules == null || rules.isEmpty()) return List.of();

        Set<LocalTime> bookedStarts = extractBookedStartTimes(existing);
        List<SlotResponse> slots = new ArrayList<>();

        for (AvailabilityRule rule : rules) {
            if (!isValidRuleForDate(rule, date)) continue;

            List<SlotResponse> ruleSlots = generateSlotsForRule(rule, date, existing);
            slots.addAll(ruleSlots);
        }

        slots.sort(Comparator.comparing(SlotResponse::start));
        return slots;
    }

    private boolean isValidRuleForDate(AvailabilityRule rule, LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        return rule.getDaysOfWeek().contains(dayOfWeek.name());
    }

    private List<SlotResponse> generateSlotsForRule(AvailabilityRule rule, LocalDate date, List<Appointment> existing) {
        List<SlotResponse> slots = new ArrayList<>();

        ZoneId zoneId = ZoneId.of(rule.getTimeZone());
        ZonedDateTime startZoned = date.atTime(rule.getStartTime()).atZone(zoneId);
        ZonedDateTime endZonedExclusive = date.atTime(rule.getEndTime()).atZone(zoneId);

        LocalTime start = startZoned.toLocalTime();
        LocalTime endExclusive = endZonedExclusive.toLocalTime();

        if (start == null || endExclusive == null || !start.isBefore(endExclusive)) return slots;

        LocalTime cursor = alignToNextFullHour(start);

        while (!cursor.isAfter(endExclusive)) {
            LocalTime slotStart = cursor; // Create a new variable for the lambda
            LocalTime slotEnd = cursor.plusHours(1); // Adjust interval to 1 hour

            if (slotEnd.isAfter(endExclusive)) break; // Stop if the slot exceeds the end time

            // Check if the slot overlaps with any existing appointment
            boolean overlaps = existing.stream().anyMatch(appt ->
                    (slotStart.isBefore(appt.getEndTime()) && slotEnd.isAfter(appt.getStartTime()))
            );

            if (!overlaps) {
                slots.add(new SlotResponse(slotStart, slotEnd));
            }
            cursor = cursor.plusHours(1); // Move to the next 1-hour interval
        }

        return slots;
    }

    private Set<LocalTime> extractBookedStartTimes(List<Appointment> existing) {
        return existing.stream()
                .map(Appointment::getStartTime)
                .collect(Collectors.toSet());
    }

    private LocalTime alignToNextFullHour(LocalTime time) {
        LocalTime aligned = time.truncatedTo(ChronoUnit.HOURS);
        return aligned.isBefore(time) ? aligned.plusHours(1) : aligned;
    }
}