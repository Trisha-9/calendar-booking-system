package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import com.trishamistrypersonal.calendar.model.AvailabilityRule;
import com.trishamistrypersonal.calendar.service.AvailabilityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    /**
     * Create or update availability for an owner.
     * This replaces existing rules for that owner.
     */
    @PostMapping
    public ResponseEntity<AvailabilityRule> setAvailability(@Valid @RequestBody AvailabilityRequest request) {
        AvailabilityRule rule = availabilityService.upsertAvailability(request);
        return ResponseEntity.ok(rule);
    }

    /**
     * Fetch availability rules for a specific owner.
     */
    @GetMapping("/{ownerId}")
    public ResponseEntity<List<AvailabilityRule>> getAvailability(@PathVariable String ownerId) {
        List<AvailabilityRule> rules = availabilityService.getRules(ownerId);
        if (rules.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(rules);
    }

    @GetMapping
    public ResponseEntity<List<AvailabilityRule>> getAllAvailability() {
        List<AvailabilityRule> rules = availabilityService.getAllRules();
        if (rules.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(rules);
    }
}

