package com.trishamistrypersonal.calendar.controller;

import com.trishamistrypersonal.calendar.model.Owner;
import com.trishamistrypersonal.calendar.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
@RequiredArgsConstructor
public class OwnerController {

    private final OwnerRepository ownerRepository;

    @PostMapping
    public ResponseEntity<Owner> createOwner(@RequestBody Owner owner) {
        return ResponseEntity.ok(ownerRepository.save(owner));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Owner> getOwner(@PathVariable String id) {
        return ResponseEntity.ok(ownerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found")));
    }

    @GetMapping
    public ResponseEntity<List<Owner>> getAllOwners() {
        return ResponseEntity.ok(ownerRepository.findAll());
    }
}