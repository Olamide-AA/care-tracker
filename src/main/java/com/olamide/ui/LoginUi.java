package com.olamide.ui;

import java.util.Scanner;

import com.olamide.domain.CareSystem;
import com.olamide.domain.InvalidCredentialException;
import com.olamide.domain.Staff;

public class LoginUi {
    private CareSystem system;
    private Scanner sc;

    public LoginUi(CareSystem system, Scanner sc) {
        this.system = system;
        this.sc = sc;
    }

    /** Returns the logged-in Staff, or null if the user quits. */
    public Staff loginScreen() {
        System.out.println();
        System.out.println("=== Welcome to Care Tracker ===");
        System.out.println("(type q as the username to quit)");

        while (true) {
            System.out.println("Username:");
            String username = sc.nextLine().trim();
            if (username.equalsIgnoreCase("q")) {
                return null;
            }
            System.out.println("Password:");
            String password = sc.nextLine();

            try {
                Staff staff = system.login(username, password);
                System.out.println("Log in successful.");
                return staff;
            } catch (InvalidCredentialException | IllegalArgumentException e) {
                System.out.println("Invalid username or password. Try again.");
            }
        }
    }
}
