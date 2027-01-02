package com.olamide.ui;

import java.time.LocalDateTime;
import java.util.Scanner;

import com.olamide.domain.CareSystem;
import com.olamide.domain.Role;
import com.olamide.domain.Staff;

public class MainMenuUi {
    private CareSystem system;
    private Staff staff;
    private Scanner sc;
    private LocalDateTime now;

    public MainMenuUi(CareSystem system, Staff staff, Scanner sc, LocalDateTime now) {
        this.system = system;
        this.staff = staff;
        this.sc = sc;
        this.now = now;
    }

    /** Runs until the staff member logs out. */
    public void show() {
        boolean isNurse = staff.hasRole(Role.NURSE);

        while (true) {
            System.out.println();
            System.out.println("=== Main Menu ===");
            System.out.println("1. My residents");
            if (isNurse) {
                System.out.println("2. Add task to a resident");
                System.out.println("3. Add staff");
            }
            System.out.println("0. Log out");

            int max = isNurse ? 3 : 1;
            int choice = ConsoleInput.readChoice(sc, 0, max);

            switch (choice) {
                case 1:
                    new ResidentMenuUi(system, staff, sc, now).show();
                    break;
                case 2:
                    new AddTaskUi(system, staff, sc, now).show();
                    break;
                case 3:
                    new AddStaffUi(system, staff, sc).createStaffScreen();
                    break;
                case 0:
                    system.logout(staff);
                    System.out.println("Logged out.");
                    return;
                default:
                    break;
            }
        }
    }
}
