package com.olamide.domain;

import java.util.ArrayList;
import java.util.List;

public class CareSystem {
    private List<Staff> staffs;
    private List<Resident> residents;

    public CareSystem() {
        this.staffs = new ArrayList<>();
        residents = new ArrayList<>();
    }

    public CareSystem(List<Staff> startingStaffs) {
        this();
        for (Staff staff : startingStaffs) {
            this.addAfterCheckingUsername(staff);
        }

    }

    public Staff login(String username, String password) throws InvalidCredentialException {
        for (Staff staff : staffs) {
            if (staff.getUsername().equals(username)) {
                if (staff.checkPassword(password)) {
                    return staff;
                }

            }

        }
        throw new InvalidCredentialException("Invalid username or password");

    }

    public void logout() {

    }

    public void addStaff(Staff newStaff, Staff by) throws IllegalArgumentException, PermissionDeniedException {

        if (by.hasRole(Role.NURSE)) {
            for (Staff staff : staffs) {
                if (staff.getUsername().equals(newStaff.getUsername())) {
                    throw new IllegalArgumentException("Username exists");
                }
            }
            staffs.add(newStaff);
            return;
        }
        throw new PermissionDeniedException("Only a nurse can add staff ");
    }

    private void addAfterCheckingUsername(Staff staff) {
        if (this.staffs.contains(staff)) {
            return;
        }
        this.staffs.add(staff);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Staff staff : staffs) {
            sb.append(staff).append("\n");
        }
        return sb.toString();
    }

}
