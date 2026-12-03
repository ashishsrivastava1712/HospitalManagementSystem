package com.example.hms.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Project Name : Hospital Management System
 * Module       : Entity Tests
 * Description  : Unit tests verifying all Role enum constants, lookup
 *                behavior, and invalid role handling.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class RoleTest {

    // Verify exactly two system roles are defined in expected order
    @Test
    void shouldContainExpectedRoleConstants() {
        Role[] roles = Role.values();

        assertEquals(2, roles.length);
        assertEquals(Role.ADMIN, roles[0]);
        assertEquals(Role.USER, roles[1]);
    }

    // Verify Role.valueOf resolves valid enum constant names
    @Test
    void shouldResolveRoleByExactName() {
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
        assertEquals(Role.USER, Role.valueOf("USER"));
        assertEquals("ADMIN", Role.ADMIN.name());
        assertEquals("USER", Role.USER.name());
    }

    // Verify invalid role name throws IllegalArgumentException
    @Test
    void shouldThrowExceptionForUnknownRoleName() {
        assertThrows(IllegalArgumentException.class, () -> Role.valueOf("DOCTOR"));
        assertThrows(IllegalArgumentException.class, () -> Role.valueOf("admin"));
    }
}
