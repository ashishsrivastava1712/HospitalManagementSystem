package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Project Name : Hospital Management System
 * Module       : Entity Tests
 * Description  : Unit tests validating constructors, Lombok builder,
 *                getters, and setters of the Patient JPA entity.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class PatientTest {

    // Verify default constructor creates an unpopulated entity instance
    @Test
    void shouldCreateEmptyPatientWithDefaultConstructor() {
        Patient patient = new Patient();

        assertNull(patient.getId());
        assertNull(patient.getName());
        assertNull(patient.getAge());
        assertNull(patient.getGender());
        assertNull(patient.getDisease());
        assertNull(patient.getAddress());
        assertNull(patient.getPhoneNumber());
    }

    // Verify all-args constructor sets all patient fields correctly
    @Test
    void shouldCreatePatientUsingAllArgsConstructor() {
        Patient patient = new Patient(
                10L,
                "Siddharth Rao",
                31,
                "Male",
                "Seasonal Flu",
                "Bengaluru, Karnataka",
                "9880011223"
        );

        assertEquals(10L, patient.getId());
        assertEquals("Siddharth Rao", patient.getName());
        assertEquals(31, patient.getAge());
        assertEquals("Male", patient.getGender());
        assertEquals("Seasonal Flu", patient.getDisease());
        assertEquals("Bengaluru, Karnataka", patient.getAddress());
        assertEquals("9880011223", patient.getPhoneNumber());
    }

    // Verify Lombok builder constructs Patient entity accurately
    @Test
    void shouldBuildPatientUsingBuilderPattern() {
        Patient patient = Patient.builder()
                .id(22L)
                .name("Kavita Joshi")
                .age(45)
                .gender("Female")
                .disease("Diabetes")
                .address("Jaipur, Rajasthan")
                .phoneNumber("9772233445")
                .build();

        assertEquals(22L, patient.getId());
        assertEquals("Kavita Joshi", patient.getName());
        assertEquals(45, patient.getAge());
        assertEquals("Female", patient.getGender());
        assertEquals("Diabetes", patient.getDisease());
        assertEquals("Jaipur, Rajasthan", patient.getAddress());
        assertEquals("9772233445", patient.getPhoneNumber());
    }

    // Verify setters modify patient details as expected
    @Test
    void shouldModifyPatientFieldsUsingSetters() {
        Patient patient = new Patient();
        patient.setId(55L);
        patient.setName("Neha Kapoor");
        patient.setAge(26);
        patient.setGender("Female");
        patient.setDisease("Allergy");
        patient.setAddress("Noida, UP");
        patient.setPhoneNumber("9810098100");

        assertEquals(55L, patient.getId());
        assertEquals("Neha Kapoor", patient.getName());
        assertEquals(26, patient.getAge());
        assertEquals("Female", patient.getGender());
        assertEquals("Allergy", patient.getDisease());
        assertEquals("Noida, UP", patient.getAddress());
        assertEquals("9810098100", patient.getPhoneNumber());
    }
}
