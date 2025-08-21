package com.trishamistrypersonal.calendar;

import com.trishamistrypersonal.calendar.dto.AvailabilityRequest;
import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.time.LocalTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AvailabilityRequestTest {

    private final Validator validator;

    public AvailabilityRequestTest() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        this.validator = factory.getValidator();
    }

    @Test
    void testValidAvailabilityRequest() {
        AvailabilityRequest request = new AvailabilityRequest(
                "owner1",
                Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0),
                "Asia/Kolkata"
        );

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void testInvalidAvailabilityRequest_BlankOwnerId() {
        AvailabilityRequest request = new AvailabilityRequest(
                "",
                Set.of("MONDAY", "TUESDAY"),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0),
                "Asia/Kolkata"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void testInvalidAvailabilityRequest_EmptyDaysOfWeek() {
        AvailabilityRequest request = new AvailabilityRequest(
                "owner1",
                Set.of(),
                LocalTime.of(9, 0),
                LocalTime.of(17, 0),
                "Asia/Kolkata"
        );

        assertFalse(validator.validate(request).isEmpty());
    }
}