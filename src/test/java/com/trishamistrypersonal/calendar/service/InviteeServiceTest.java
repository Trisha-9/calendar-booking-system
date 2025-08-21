package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.model.Invitee;
import com.trishamistrypersonal.calendar.repository.InviteeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class InviteeServiceTest {

    private InviteeRepository repository;
    private InviteeService service;

    @BeforeEach
    void setUp() {
        repository = mock(InviteeRepository.class);
        service = new InviteeService(repository);
    }

    @Test
    void testGetInviteeById() {
        Invitee invitee = new Invitee("invitee1", "John Doe", "john@example.com");
        when(repository.findById("invitee1")).thenReturn(Optional.of(invitee));

        Invitee result = service.getInviteeById("invitee1");

        assertEquals("invitee1", result.getId());
        verify(repository, times(1)).findById("invitee1");
    }

    @Test
    void testGetInviteeById_NotFound() {
        when(repository.findById("invitee1")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.getInviteeById("invitee1"));
    }
}