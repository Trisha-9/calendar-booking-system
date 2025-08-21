package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.repository.AvailabilityRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final AvailabilityRuleRepository repository;

    public AvailabilityRule upsertAvailability(AvailabilityRequest req) {
        // Remove existing rules for the owner
        repository.deleteAll(repository.findByOwnerId(req.ownerId()));

        // Create a new rule for the owner
        AvailabilityRule newRule = AvailabilityRule.builder()
                .ownerId(req.ownerId())
                .daysOfWeek(req.daysOfWeek())
                .startTime(req.startTime())
                .endTime(req.endTime())
                .timeZone(req.timeZone())
                .build();

        return repository.save(newRule);
    }

    public List<AvailabilityRule> getRules(String ownerId) {
        return repository.findByOwnerId(ownerId);
    }

    public List<AvailabilityRule> getAllRules() {
        return repository.findAll();
    }
}