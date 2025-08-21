package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.model.Owner;
import com.trishamistrypersonal.calendar.repository.OwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public Owner getOwnerById(String ownerId) {
        return ownerRepository.findById(ownerId)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found for ID: " + ownerId));
    }
}