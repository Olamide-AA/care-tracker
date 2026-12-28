package com.olamide.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.olamide.data.SeedData;

public class LoginTest {
    private CareSystem system;
    private Staff staff;

    @BeforeEach
    void setUp() {
        system = new CareSystem(SeedData.createStaff(), SeedData.createResidents());
        staff = system.getStaff("medtech1");

    }

    @Test
    void invalidUsernameThrowsErrow() {
        assertThrows(InvalidCredentialException.class, () -> system.login("medtech2", "mEdtEch"));
    }

    @Test
    void invalidPasswordThrowsErrow() {
        assertThrows(InvalidCredentialException.class, () -> system.login("medtech1", "mAdtEch"));
    }

    @Test
    void successfulLoginReturnsStaff() {
        try {
            assertEquals(staff, system.login("medtech1", "medtEch"));
        } catch (InvalidCredentialException e) {
            e.getMessage();
        }

    }
}
