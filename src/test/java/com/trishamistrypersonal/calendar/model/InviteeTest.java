package com.trishamistrypersonal.calendar.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InviteeTest {

    @Test
    void testInviteeBuilder() {
        Invitee invitee = Invitee.builder()
                .id("invitee1")
                .name("John Doe")
                .email("john@example.com")
                .build();

        assertEquals("invitee1", invitee.getId());
        assertEquals("John Doe", invitee.getName());
        assertEquals("john@example.com", invitee.getEmail());
    }
}