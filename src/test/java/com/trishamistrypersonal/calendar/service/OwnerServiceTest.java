package com.trishamistrypersonal.calendar.service;

import com.trishamistrypersonal.calendar.model.Owner;
import com.trishamistrypersonal.calendar.repository.OwnerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class OwnerServiceTest {

    private OwnerRepository repository;
    private OwnerService service;

    @BeforeEach
    void setUp() {
        repository = mock(OwnerRepository.class);
        service = new OwnerService(repository);
    }

    @Test
    void testGetOwnerById() {
        Owner owner = new Owner("owner1", "Jane Doe", "jane@example.com");
        when(repository.findById("owner1")).thenReturn(Optional.of(owner));

        Owner result = service.getOwnerById("owner1");

        assertEquals("owner1", result.getId());
        verify(repository, times(1)).findById("owner1");
    }

    @Test
    void testGetOwnerById_NotFound() {
        when(repository.findById("owner1")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.getOwnerById("owner1"));
    }
}