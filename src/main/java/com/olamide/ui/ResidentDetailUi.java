package com.olamide.ui;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.olamide.domain.ExcuseReason;
import com.olamide.domain.Resident;
import com.olamide.domain.ResidentUpdate;
import com.olamide.domain.Shift;
import com.olamide.domain.Staff;
import com.olamide.domain.Task;

public class ResidentDetailUi {
    private Resident resident;
    private Staff staff;
    private Scanner sc;
    private LocalDateTime now;
    private Shift shift;

    public ResidentDetailUi(Resident resident, Staff staff, Scanner sc, LocalDateTime now, Shift shift) {
        this.resident = resident;
        this.staff = staff;
        this.sc = sc;
        this.now = now;
        this.shift = shift;
    }

    public void show() {
        showNewUpdates();

        while (true) {
            List<Task> overdue = resident.getOverdueTasks(now, shift.getStart(), shift.getEnd());
            List<Task> due = resident.getDueTasks(now, shift.getEnd());
            List<Task> missed = resident.getMissedTasks();

            List<Task> all = new ArrayList<>();
            System.out.println();
            System.out.println("=== " + resident + " ===");
            printSection("OVERDUE", overdue, all);
            printSection("DUE", due, all);
            printSection("MISSED", missed, all);
            if (all.isEmpty()) {
                System.out.println("Nothing due, overdue or missed.");
            }
            System.out.println("0. Back");

            int choice = ConsoleInput.readChoice(sc, 0, all.size());
            if (choice == 0) {
                return;
            }
            taskActions(all.get(choice - 1));
        }
    }

    private void printSection(String title, List<Task> tasks, List<Task> all) {
        if (tasks.isEmpty()) {
            return;
        }
        System.out.println("-- " + title + " --");
        for (Task t : tasks) {
            all.add(t);
            System.out.println(all.size() + ". " + t);
        }
    }

    private void showNewUpdates() {
        List<ResidentUpdate> updates = resident.newUpdatesFor(staff);
        if (updates.isEmpty()) {
            return;
        }

        System.out.println();
        System.out.println("!!! " + updates.size() + " new update(s) for this resident !!!");
        for (ResidentUpdate u : updates) {
            System.out.println("- " + u);
        }
        ConsoleInput.pause(sc, "Press Enter to confirm you've read these updates.");
        for (ResidentUpdate u : updates) {
            u.acknowledge(staff);
        }
    }

    private void taskActions(Task task) {
        System.out.println();
        System.out.println(task);
        System.out.println("1. Complete");
        System.out.println("2. Refused by resident");
        System.out.println("3. Excuse");
        System.out.println("0. Back");

        int choice = ConsoleInput.readChoice(sc, 0, 3);
        try {
            switch (choice) {
                case 1:
                    task.complete(staff, now);
                    System.out.println("Task completed.");
                    break;
                case 2:
                    String reason = ConsoleInput.readNonEmpty(sc, "What did the resident say or do?");
                    task.refuse(staff, now, reason);
                    System.out.println("Task marked refused.");
                    break;
                case 3:
                    ExcuseReason excuse = pickExcuseReason();
                    task.excuse(staff, now, excuse);
                    System.out.println("Task excused.");
                    break;
                default:
                    break;
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Couldn't update task: " + e.getMessage());
        }
    }

    private ExcuseReason pickExcuseReason() {
        ExcuseReason[] reasons = ExcuseReason.values();
        System.out.println("Reason:");
        for (int i = 0; i < reasons.length; i++) {
            System.out.println((i + 1) + ". " + reasons[i]);
        }
        int choice = ConsoleInput.readChoice(sc, 1, reasons.length);
        return reasons[choice - 1];
    }
}
