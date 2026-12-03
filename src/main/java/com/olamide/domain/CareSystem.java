package com.olamide.domain;

import java.util.ArrayList;
import java.util.List;

public class CareSystem {
    private List<Staff> staffs;
    private List<Resident> residents;

    public CareSystem(List<Staff> startingStaffs) {
        this.staffs = new ArrayList<>();
        this.residents = new ArrayList<>();
        for (Staff staff : startingStaffs) {
            this.addAfterCheckingUsername(staff);
        }

    }

    public void addStaff(Staff newStaff, Staff by)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        if (by.isLoggedIn()) {
            if (by.hasRole(Role.NURSE)) {
                addAfterCheckingUsername(newStaff);
                return;
            }
            throw new PermissionDeniedException("Only a nurse can add staff ");
        }
        throw new NotLoggedInException("Must be logged in to add new staff");

    }

    public void addResident(Resident newResident, Staff by)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        if (by.isLoggedIn()) {
            if (by.hasRole(Role.NURSE)) {
                for (Resident resident : residents) {
                    if (resident.getRoomNumber().equals(newResident.getRoomNumber())) {
                        throw new IllegalArgumentException("Cannot add a resident to an occupied room");
                    }
                    if (resident.equals(newResident)) {
                        throw new IllegalArgumentException(
                                "Cannot add a resident with the same name and date of birth");

                    }
                }
                residents.add(newResident);
                return;
            }
            throw new PermissionDeniedException("Only a nurse can add new residents");
        }
        throw new NotLoggedInException("Must be logged in to add new resident");

    }

    public Staff login(String username, String password) throws InvalidCredentialException {
        for (Staff staff : staffs) {
            if (staff.getUsername().equals(username)) {
                if (staff.checkPassword(password)) {
                    staff.login();
                    return staff;
                }

            }

        }
        throw new InvalidCredentialException("Invalid username or password");

    }

    public void logout() {

    }

    private void addAfterCheckingUsername(Staff staff) throws IllegalArgumentException {
        for (Staff s : staffs) {
            if (s.getUsername().equals(staff.getUsername())) {
                throw new IllegalArgumentException("Staff with the same username exists");
            }
        }
        this.staffs.add(staff);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Staff staff : staffs) {
            sb.append(staff).append("\n");
        }

        for (Resident resident : residents) {
            sb.append(resident).append("\n");
        }
        return sb.toString();
    }

}
