package com.olamide.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.olamide.data.SeedData;

public class CareSystemTest {
    private static final String NURSE_USERNAME = "admin";
    private static final String NURSE_PASSWORD = "aDm1n";

    private static final LocalDateTime START = LocalDateTime.of(2026, 12, 8, 22, 0);
    private static final LocalDateTime END = LocalDateTime.of(2026, 12, 9, 6, 0);
    private static final LocalDateTime DURING = LocalDateTime.of(2026, 12, 8, 23, 0);

    private CareSystem system;
    private Staff newCaregiver;

    @BeforeEach
    void setup() {
        system = new CareSystem(SeedData.createStaff(), SeedData.createResidents());
        newCaregiver = new Staff("Spinach Dip", "spinach", "spinach1", Role.CAREGIVER);
    }

    // ---------- login ----------

    @Test
    void loginWithWrongPasswordThrows() {
        assertThrows(InvalidCredentialException.class, () -> system.login("caregiver1", "wrong"));
    }

    @Test
    void loginWithUnknownUsernameThrows() {
        assertThrows(InvalidCredentialException.class, () -> system.login("nobody", "caregiver00"));
    }

    @Test
    void nurseCanAddStaff() throws Exception {
        Staff nurse = system.login(NURSE_USERNAME, NURSE_PASSWORD);
        system.addStaff(newCaregiver, nurse);
        assertEquals(newCaregiver, system.getStaff("spinach"));
    }

    @Test
    void notLoggedInStaffCannotAddStaff() {
        Staff nurse = system.getStaff(NURSE_USERNAME);
        assertThrows(NotLoggedInException.class, () -> system.addStaff(newCaregiver, nurse));
    }

    @Test
    void caregiverCannotAddStaff() throws Exception {
        Staff caregiver = system.login("caregiver1", "caregiver00");
        assertThrows(PermissionDeniedException.class, () -> system.addStaff(newCaregiver, caregiver));
    }

    @Test
    void getStaffWithUnknownUsernameThrows() {
        assertThrows(IllegalArgumentException.class, () -> system.getStaff("nobody"));
    }

    @Test
    void notLoggedInStaffCannotAddShift() {
        Staff nurse = system.getStaff(NURSE_USERNAME);
        Shift shift = new Shift(START, END, system.getStaff("caregiver1"));
        assertThrows(NotLoggedInException.class, () -> system.addShift(shift, nurse));
    }

    @Test
    void staffCanGetTheirOwnShift() throws Exception {
        Staff nurse = system.login(NURSE_USERNAME, NURSE_PASSWORD);
        Staff caregiver = system.login("caregiver1", "caregiver00");
        Shift shift = new Shift(START, END, caregiver);
        system.addShift(shift, nurse);

        assertEquals(shift, system.getShift(DURING, "caregiver1", caregiver));
    }

    @Test
    void nurseCanGetAnotherStaffsShift() throws Exception {
        Staff nurse = system.login(NURSE_USERNAME, NURSE_PASSWORD);
        Staff caregiver = system.getStaff("caregiver1");
        Shift shift = new Shift(START, END, caregiver);
        system.addShift(shift, nurse);

        assertEquals(shift, system.getShift(DURING, "caregiver1", nurse));
    }

    @Test
    void caregiverCannotGetAnotherStaffsShift() throws Exception {
        Staff nurse = system.login(NURSE_USERNAME, NURSE_PASSWORD);
        system.addShift(new Shift(START, END, system.getStaff("caregiver1")), nurse);

        Staff otherCaregiver = system.login("caregiver2", "caregiver00");
        assertThrows(PermissionDeniedException.class,
                () -> system.getShift(DURING, "caregiver1", otherCaregiver));
    }

    @Test
    void notLoggedInStaffCannotGetShift() {
        Staff caregiver = system.getStaff("caregiver1");
        assertThrows(NotLoggedInException.class, () -> system.getShift(DURING, "caregiver1", caregiver));
    }

    @Test
    void getResidentWithUnknownRoomThrows() {
        assertThrows(IllegalArgumentException.class, () -> system.getResident("999"));
    }

    // notLoggedInStaffCannotAddResident

    // onlyANurseCanAddResident

    // onlyANurseCanAssignResident

    // getAssignedResidentReturnsShiftAssignedResident
}