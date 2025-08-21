package com.trishamistrypersonal.calendar.model;

import com.trishamistrypersonal.calendar.dto.BookAppointmentRequest;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class OwnerTest {

    @Test
    void testOwnerBuilder() {
        Owner owner = Owner.builder()
                .id("owner1")
                .name("Jane Doe")
                .email("jane@example.com")
                .build();

        assertEquals("owner1", owner.getId());
        assertEquals("Jane Doe", owner.getName());
        assertEquals("jane@example.com", owner.getEmail());
    }
}