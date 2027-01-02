package com.olamide.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CareSystem {
    private List<Staff> staffs;
    private List<Resident> residents;
    private List<Shift> shifts;

    public CareSystem(List<Staff> startingStaffs, List<Resident> startingResidents) {
        this.staffs = new ArrayList<>();
        this.residents = new ArrayList<>();
        this.shifts = new ArrayList<>();
        for (Staff staff : startingStaffs) {
            this.addAfterCheckingUsername(staff);
        }
        for (Resident resident : startingResidents) {
            this.addAfterCheckingRoomNumberAndEquality(resident);
        }

    }

    public Staff getStaff(String username) throws IllegalArgumentException {
        for (Staff staff : staffs) {
            if (staff.getUsername().equals(username)) {
                return staff;
            }
        }
        throw new IllegalArgumentException("Staff not found");
    }

    public Resident getResident(String roomNumber) throws IllegalArgumentException {
        for (Resident resident : residents) {
            if (resident.getRoomNumber().equals(roomNumber)) {
                return resident;
            }
        }
        throw new IllegalArgumentException("Resident not found");
    }

    public Shift getShift(LocalDateTime now, String username, Staff by)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        if (by.isLoggedIn()) {
            Staff staff = this.getStaff(username);

            if (by.equals(staff) || by.hasRole(Role.NURSE)) {

                for (Shift shift : shifts) {
                    if (!(now.isBefore(shift.getStart())) && now.isBefore(shift.getEnd())
                            && shift.getCaregiver().equals(staff)) {
                        return shift;
                    }
                }

                throw new IllegalArgumentException("Shift not found");
            }
            throw new PermissionDeniedException("You can only look up your own shift if you're not a nurse");
        }
        throw new NotLoggedInException("Must be logged in to view shift");
    }

    public Shift getShift(LocalDateTime start, LocalDateTime end, String username, Staff by)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        Staff staff = this.getStaff(username);
        if (by.isLoggedIn()) {
            if (by.equals(staff) || by.hasRole(Role.NURSE)) {

                for (Shift shift : shifts) {
                    if (shift.getStart().equals(start) && shift.getEnd().equals(end)
                            && shift.getCaregiver().equals(staff)) {
                        return shift;
                    }
                }

                throw new IllegalArgumentException("Shift not found");
            }
            throw new PermissionDeniedException("You can only look up your own shift if you're not a nurse");
        }
        throw new NotLoggedInException("Must be logged in to view shift");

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
                addAfterCheckingRoomNumberAndEquality(newResident);
                return;
            }
            throw new PermissionDeniedException("Only a nurse can add new residents");
        }
        throw new NotLoggedInException("Must be logged in to add new resident");

    }

    public void addShift(Shift newShift, Staff by)
            throws NotLoggedInException, PermissionDeniedException, IllegalArgumentException {
        if (by.isLoggedIn()) {
            if (by.hasRole(Role.NURSE)) {
                for (Shift shift : shifts) {
                    if (shift.equals(newShift)) {
                        throw new IllegalArgumentException("Shift exists already");
                    }
                }
                this.shifts.add(newShift);
                return;
            }
            throw new PermissionDeniedException("Only a nurse can add new shift");

        }
        throw new NotLoggedInException("Must be logged in to add new shift");

    }

    public void assignResident(LocalDateTime start, LocalDateTime end, String staffUsername, String residentRoomNumber,
            Staff by)
            throws PermissionDeniedException, NotLoggedInException, IllegalArgumentException {
        if (by.isLoggedIn()) {
            Shift shift = this.getShift(start, end, staffUsername, by);
            Resident resident = this.getResident(residentRoomNumber);
            shift.assignResident(resident, by);
            return;
        }
        throw new NotLoggedInException("Must be logged in to assign resident to a shift");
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

    public void logout(Staff staff) {
        staff.logout();
    }

    public List<Resident> getAssignedResident(LocalDateTime now, String username, Staff by)
            throws PermissionDeniedException, NotLoggedInException {
        Shift shift = this.getShift(now, username, by);
        return shift.getAssignedResidents();
    }

    private void addAfterCheckingUsername(Staff newStaff) throws IllegalArgumentException {
        for (Staff staff : staffs) {
            if (staff.getUsername().equals(newStaff.getUsername())) {
                throw new IllegalArgumentException("Staff with the same username exists");
            }
        }
        this.staffs.add(newStaff);
    }

    private void addAfterCheckingRoomNumberAndEquality(Resident newResident) throws IllegalArgumentException {
        for (Resident resident : this.residents) {
            if (resident.getRoomNumber().equals(newResident.getRoomNumber())) {
                throw new IllegalArgumentException("Cannot add a resident to an occupied room");
            }
            if (resident.equals(newResident)) {
                throw new IllegalArgumentException(
                        "Cannot add a resident with the same name and date of birth");

            }
        }
        residents.add(newResident);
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

        for (Shift shift : shifts) {
            sb.append(shift).append("\n");
        }
        return sb.toString();
    }

}
