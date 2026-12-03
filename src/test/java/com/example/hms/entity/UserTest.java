package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Project Name : Hospital Management System
 * Module       : Entity Tests
 * Description  : Unit tests validating constructors, builder pattern,
 *                and mutators of the User JPA entity.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class UserTest {

    // Verify no-arg constructor leaves all fields uninitialized
    @Test
    void shouldInitializeEmptyUserWithDefaultConstructor() {
        User user = new User();

        assertNull(user.getId());
        assertNull(user.getName());
        assertNull(user.getEmail());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }

    // Verify all-args constructor sets user identity, credentials, and role
    @Test
    void shouldCreateUserUsingAllArgsConstructor() {
        User user = new User(
                7L,
                "Ashish Srivastava",
                "ashish.admin@hms.org",
                "$2a$10$hashedSecretValue",
                Role.ADMIN
        );

        assertEquals(7L, user.getId());
        assertEquals("Ashish Srivastava", user.getName());
        assertEquals("ashish.admin@hms.org", user.getEmail());
        assertEquals("$2a$10$hashedSecretValue", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }

    // Verify Lombok builder constructs a standard USER account properly
    @Test
    void shouldBuildUserUsingBuilderPattern() {
        User user = User.builder()
                .id(12L)
                .name("Dr. Kabir Sen")
                .email("kabir.sen@hms.org")
                .password("$2a$10$encodedPass")
                .role(Role.USER)
                .build();

        assertEquals(12L, user.getId());
        assertEquals("Dr. Kabir Sen", user.getName());
        assertEquals("kabir.sen@hms.org", user.getEmail());
        assertEquals("$2a$10$encodedPass", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }

    // Verify setters update account fields and role reassignment
    @Test
    void shouldUpdateUserAttributesViaSetters() {
        User user = new User();
        user.setId(99L);
        user.setName("Sneha Kulkarni");
        user.setEmail("sneha.k@hms.org");
        user.setPassword("encodedHash123");
        user.setRole(Role.USER);

        // Promote user role to ADMIN
        user.setRole(Role.ADMIN);

        assertEquals(99L, user.getId());
        assertEquals("Sneha Kulkarni", user.getName());
        assertEquals("sneha.k@hms.org", user.getEmail());
        assertEquals("encodedHash123", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
    }
}
