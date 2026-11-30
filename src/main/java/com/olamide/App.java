package com.olamide;

import main.java.com.olamide.domain.CareSystem;
import main.java.com.olamide.domain.InvalidCredentialException;
import main.java.com.olamide.domain.PermissionDeniedException;
import main.java.com.olamide.domain.Role;
import main.java.com.olamide.domain.Staff;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        CareSystem system = new CareSystem();
        Staff nurse = new Staff("Sarah", "sarah2", "243", Role.NURSE);
        Staff julie = new Staff("Julie", "julie2", "See", Role.MED_TECH);
        Staff julie2 = new Staff("Julie", "julien", "See", Role.MED_TECH);
        try {
            system.addStaff(julie, nurse);
            System.out.println(system.login("julie2", "See"));
            system.login("julie2", "See");

        } catch (PermissionDeniedException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InvalidCredentialException e) {
            System.out.println(e.getMessage());
        }

    }

}
