package com.olamide.ui;

import java.util.Scanner;

public final class ConsoleInput {

    private ConsoleInput() {
    }

    public static int readChoice(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(line);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // fall through to the retry message
            }
            System.out.println("Enter a number between " + min + " and " + max + ":");
        }
    }

    public static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This can't be empty.");
        }
    }

    public static boolean readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt + " (y/n)");
            String line = sc.nextLine().trim().toLowerCase();
            if (line.equals("y")) {
                return true;
            }
            if (line.equals("n")) {
                return false;
            }
            System.out.println("Enter y or n.");
        }
    }

    public static void pause(Scanner sc, String prompt) {
        System.out.println(prompt);
        sc.nextLine();
    }
}
