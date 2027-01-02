package com.olamide;

import java.time.LocalDateTime;
import java.util.Scanner;

import com.olamide.data.DemoData;
import com.olamide.data.SeedData;
import com.olamide.domain.CareSystem;
import com.olamide.domain.Staff;
import com.olamide.ui.LoginUi;
import com.olamide.ui.MainMenuUi;

public class App {

    // Demo clock so the seeded Dec 3 shift is "now". Swap for LocalDateTime.now()
    // once SeedData uses times relative to today.
    private static final LocalDateTime DEMO_NOW = LocalDateTime.of(2026, 12, 3, 16, 0);

    public static void main(String[] args) {
        CareSystem system = new CareSystem(SeedData.createStaff(), SeedData.createResidents());
        DemoData.load(system);

        Scanner sc = new Scanner(System.in);
        LoginUi loginUi = new LoginUi(system, sc);

        while (true) {
            Staff staff = loginUi.loginScreen();
            if (staff == null) {
                break;
            }
            new MainMenuUi(system, staff, sc, DEMO_NOW).show();
        }
        System.out.println("Goodbye.");
    }
}
