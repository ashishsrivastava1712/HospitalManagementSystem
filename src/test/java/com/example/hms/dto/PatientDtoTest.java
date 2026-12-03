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
 * Description  : Unit tests covering field initialization, mutators, and
 *                positive/negative Jakarta validation rules for PatientDto.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class PatientDtoTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    // Set up shared Jakarta validator instance
    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    // Release validator factory resources after tests
    @AfterAll
    static void tearDownValidator() {
        if (validatorFactory != null) {
            validatorFactory.close();
        }
    }

    // Verify all-args constructor sets every patient property accurately
    @Test
    void shouldCreatePatientDtoUsingParameterizedConstructor() {
        PatientDto dto = new PatientDto(
                101L,
                "Ananya Deshmukh",
                34,
                "Female",
                "Migraine",
                "Pune, Maharashtra",
                "9820112233"
        );

        assertEquals(101L, dto.getId());
        assertEquals("Ananya Deshmukh", dto.getName());
        assertEquals(34, dto.getAge());
        assertEquals("Female", dto.getGender());
        assertEquals("Migraine", dto.getDisease());
        assertEquals("Pune, Maharashtra", dto.getAddress());
        assertEquals("9820112233", dto.getPhoneNumber());
    }

    // Verify default constructor and setters update every field
    @Test
    void shouldUpdateAllFieldsUsingSetters() {
        PatientDto dto = new PatientDto();
        dto.setId(205L);
        dto.setName("Vikram Singh");
        dto.setAge(42);
        dto.setGender("Male");
        dto.setDisease("Hypertension");
        dto.setAddress("Lucknow, UP");
        dto.setPhoneNumber("9911223344");

        assertEquals(205L, dto.getId());
        assertEquals("Vikram Singh", dto.getName());
        assertEquals(42, dto.getAge());
        assertEquals("Male", dto.getGender());
        assertEquals("Hypertension", dto.getDisease());
        assertEquals("Lucknow, UP", dto.getAddress());
        assertEquals("9911223344", dto.getPhoneNumber());
    }

    // Verify fully populated valid PatientDto yields zero validation errors
    @Test
    void shouldPassValidationForValidPatientDto() {
        PatientDto dto = new PatientDto(1L, "Priya Menon", 29, "Female", "Asthma", "Kochi", "9845012345");
        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
    }

    // Verify non-positive age violates @Min(1) constraint
    @Test
    void shouldRejectZeroOrNegativeAge() {
        PatientDto dto = new PatientDto(1L, "Priya Menon", 0, "Female", "Asthma", "Kochi", "9845012345");
        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(1, violations.size());
        assertEquals("Age must be greater than zero", violations.iterator().next().getMessage());
    }

    // Verify missing required string fields report violations for every blank attribute
    @Test
    void shouldReportViolationsWhenRequiredFieldsAreBlank() {
        PatientDto dto = new PatientDto(null, "", 25, " ", "", "", " ");
        Set<ConstraintViolation<PatientDto>> violations = validator.validate(dto);

        assertEquals(5, violations.size());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Patient name is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Gender is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Disease is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Address is required")));
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Phone number is required")));
    }
}
