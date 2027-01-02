package com.olamide.ui;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import com.olamide.domain.CareSystem;
import com.olamide.domain.NotLoggedInException;
import com.olamide.domain.PermissionDeniedException;
import com.olamide.domain.Resident;
import com.olamide.domain.Shift;
import com.olamide.domain.Staff;

public class ResidentMenuUi {
    private CareSystem system;
    private Staff staff;
    private Scanner sc;
    private LocalDateTime now;

    public ResidentMenuUi(CareSystem system, Staff staff, Scanner sc, LocalDateTime now) {
        this.system = system;
        this.staff = staff;
        this.sc = sc;
        this.now = now;
    }

    public void show() {
        Shift shift;
        try {
            shift = system.getShift(now, staff.getUsername(), staff);
        } catch (NotLoggedInException | PermissionDeniedException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (shift == null) {
            System.out.println("You don't have a shift right now.");
            return;
        }

        while (true) {
            List<Resident> residents = shift.getAssignedResidents();
            if (residents.isEmpty()) {
                System.out.println("No residents are assigned to your shift.");
                return;
            }

            List<String> counts = shift.getResidentsTaskCount(now);

            System.out.println();
            System.out.println("=== My Residents ===");
            for (int i = 0; i < residents.size(); i++) {
                System.out.println((i + 1) + ". " + counts.get(i));
            }
            System.out.println("0. Back");

            int choice = ConsoleInput.readChoice(sc, 0, residents.size());
            if (choice == 0) {
                return;
            }
            new ResidentDetailUi(residents.get(choice - 1), staff, sc, now, shift).show();
        }
    }
}
