package com.olamide.ui;

import java.util.Scanner;

import com.olamide.domain.CareSystem;
import com.olamide.domain.NotLoggedInException;
import com.olamide.domain.PermissionDeniedException;
import com.olamide.domain.Role;
import com.olamide.domain.Staff;

public class AddStaffUi {
    private CareSystem system;
    private Staff by;
    private Scanner sc;

    public AddStaffUi(CareSystem system, Staff by, Scanner sc) {
        this.system = system;
        this.by = by;
        this.sc = sc;
    }

    public void createStaffScreen() {
        System.out.println("Welcome to staff creation");

        System.out.println("Enter new staff name: ");
        String name = sc.nextLine();

        System.out.println("Enter new staff username: ");
        String username = sc.nextLine();

        System.out.println("Enter new staff password: ");
        String password = sc.nextLine();

        Role role = null;

        int option = 0;
        while (option == 0) {
            System.out.println("Choose staff role");
            System.out.println("1.Caregiver");
            System.out.println("2.Medication Aide");
            System.out.println("3.Nurse");
            String input = sc.nextLine();

            try {
                option = Integer.parseInt(input);
                switch (option) {
                    case 1:
                        role = Role.CAREGIVER;
                        break;
                    case 2:
                        role = Role.MED_TECH;
                        break;
                    case 3:
                        role = Role.NURSE;
                        break;
                    default:
                        option = 0;
                        System.out.println("Enter a number between 1 and 3");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number");
            }
        }
        Staff newStaff = new Staff(name, username, password, role);

        try {
            system.addStaff(newStaff, by);
            System.out.println(name + " has been added as a staff");

        } catch (NotLoggedInException e) {
            System.out.println(e.getMessage());
        } catch (PermissionDeniedException e) {
            System.out.println(e.getMessage());
        }
    }
}
