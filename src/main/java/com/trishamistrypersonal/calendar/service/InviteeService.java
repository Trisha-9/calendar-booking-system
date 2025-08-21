package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.model.Invitee;
import com.trishamistrypersonal.calendar.repository.InviteeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InviteeService {

    private final InviteeRepository inviteeRepository;

    public Invitee getInviteeById(String inviteeId) {
        return inviteeRepository.findById(inviteeId)
                .orElseThrow(() -> new IllegalArgumentException("Invitee not found for ID: " + inviteeId));
    }
}