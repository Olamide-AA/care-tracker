package com.olamide.ui;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import com.olamide.domain.CareSystem;
import com.olamide.domain.Resident;
import com.olamide.domain.Staff;
import com.olamide.domain.Task;

public class AddTaskUi {
    private CareSystem system;
    private Staff staff;
    private Scanner sc;
    private LocalDateTime now;

    public AddTaskUi(CareSystem system, Staff staff, Scanner sc, LocalDateTime now) {
        this.system = system;
        this.staff = staff;
        this.sc = sc;
        this.now = now;
    }

    public void show() {
        System.out.println();
        System.out.println("=== Add Task ===");

        Resident resident = pickResident();
        String description = ConsoleInput.readNonEmpty(sc, "Task description:");
        LocalDateTime due = readDueTime();
        boolean canLogNow = ConsoleInput.readYesNo(sc, "Can this be logged early (more than an hour before due)?");

        Task task = new Task(description, due, canLogNow);
        try {
            resident.addTask(task, staff);
            System.out.println("Task added to " + resident + ".");
        } catch (Exception e) {
            System.out.println("Couldn't add task: " + e.getMessage());
        }
    }

    private Resident pickResident() {
        while (true) {
            String room = ConsoleInput.readNonEmpty(sc, "Resident room number:");
            try {
                return system.getResident(room);
            } catch (IllegalArgumentException e) {
                System.out.println("No resident in room " + room + ".");
            }
        }
    }

    private LocalDateTime readDueTime() {
        while (true) {
            String input = ConsoleInput.readNonEmpty(sc, "Due time today (HH:mm, e.g. 21:00):");
            try {
                LocalTime time = LocalTime.parse(input);
                return now.toLocalDate().atTime(time);
            } catch (DateTimeParseException e) {
                System.out.println("Use 24-hour HH:mm format.");
            }
        }
    }
}
