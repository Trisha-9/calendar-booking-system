package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.model.Invitee;
import com.trishamistrypersonal.calendar.repository.InviteeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invitees")
@RequiredArgsConstructor
public class InviteeController {

    private final InviteeRepository inviteeRepository;

    @PostMapping
    public ResponseEntity<Invitee> createInvitee(@RequestBody Invitee invitee) {
        return ResponseEntity.ok(inviteeRepository.save(invitee));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invitee> getInvitee(@PathVariable String id) {
        return ResponseEntity.ok(inviteeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invitee not found")));
    }

    @GetMapping
    public ResponseEntity<List<Invitee>> getAllInvitees() {
        return ResponseEntity.ok(inviteeRepository.findAll());
    }
}