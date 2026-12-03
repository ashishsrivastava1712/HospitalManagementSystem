package com.example.hms.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Project Name : Hospital Management System
 * Module       : DTO Tests
 * Description  : Unit tests verifying constructors, getters, and setters
 *                for the AuthResponse JWT payload DTO.
 * Author       : Ashish Srivastava
 * Date         : 04/12/2026
 */

class AuthResponseTest {

    // Verify default constructor initializes token as null
    @Test
    void shouldInitializeWithNullTokenByDefault() {
        AuthResponse response = new AuthResponse();

        assertNull(response.getToken());
    }

    // Verify parameterized constructor stores provided JWT string
    @Test
    void shouldStoreTokenViaParameterizedConstructor() {
        String sampleJwt = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.samplePayload.signature";
        AuthResponse response = new AuthResponse(sampleJwt);

        assertEquals(sampleJwt, response.getToken());
    }

    // Verify setToken updates existing token value cleanly
    @Test
    void shouldUpdateTokenUsingSetter() {
        AuthResponse response = new AuthResponse("initial.token.value");
        response.setToken("refreshed.jwt.token");

        assertEquals("refreshed.jwt.token", response.getToken());
    }

    // Verify token can be cleared by assigning null
    @Test
    void shouldAllowClearingTokenToNull() {
        AuthResponse response = new AuthResponse("active.jwt.token");
        response.setToken(null);

        assertNull(response.getToken());
    }
}
