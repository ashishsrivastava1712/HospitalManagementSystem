package com.example.hms.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Project Name : Hospital Management System
 * Module       : DTO Tests
 * Description  : Unit tests verifying constructors, accessors, and validation
 *                constraints for AuthRequest.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class AuthRequestTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    // Initialize Jakarta bean validator before executing test cases
    @BeforeAll
    static void initializeValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    // Close validator factory after all tests complete
    @AfterAll
    static void closeValidatorFactory() {
        if (validatorFactory != null) {
            validatorFactory.close();
        }
    }

    // Verify parameterized constructor assigns all fields accurately
    @Test
    void shouldConstructAuthRequestWithAllFields() {
        AuthRequest request = new AuthRequest("Ashish Srivastava", "ashish@hospital.org", "Secure@2026");

        assertEquals("Ashish Srivastava", request.getName());
        assertEquals("ashish@hospital.org", request.getEmail());
        assertEquals("Secure@2026", request.getPassword());
    }

    // Verify default constructor and mutators update state properly
    @Test
    void shouldPopulateFieldsUsingSetters() {
        AuthRequest request = new AuthRequest();
        request.setName("Dr. Meera Nair");
        request.setEmail("meera.nair@hospital.org");
        request.setPassword("Clinic#456");

        assertEquals("Dr. Meera Nair", request.getName());
        assertEquals("meera.nair@hospital.org", request.getEmail());
        assertEquals("Clinic#456", request.getPassword());
    }

    // Verify valid credentials pass all Bean Validation rules with zero violations
    @Test
    void shouldPassValidationWhenInputIsValid() {
        AuthRequest request = new AuthRequest("Rohan Verma", "rohan.verma@clinic.in", "Pass@1234");
        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }

    // Verify blank email triggers NotBlank constraint violation
    @Test
    void shouldFailValidationWhenEmailIsBlank() {
        AuthRequest request = new AuthRequest("Rohan Verma", "   ", "Pass@1234");
        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("email")));
    }

    // Verify malformed email address fails Email format validation
    @Test
    void shouldFailValidationWhenEmailFormatIsInvalid() {
        AuthRequest request = new AuthRequest("Rohan Verma", "invalid-email-format", "Pass@1234");
        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Enter a valid email address")));
    }

    // Verify blank password fails NotBlank validation rule
    @Test
    void shouldFailValidationWhenPasswordIsBlank() {
        AuthRequest request = new AuthRequest("Rohan Verma", "rohan@clinic.in", "");
        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Password is required")));
    }
}
