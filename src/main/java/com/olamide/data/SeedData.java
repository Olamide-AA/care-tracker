package com.olamide.data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.olamide.domain.CareSystem;
import com.olamide.domain.Resident;
import com.olamide.domain.Role;
import com.olamide.domain.Shift;
import com.olamide.domain.Staff;
import com.olamide.domain.Task;

public class SeedData {
    public static List<Staff> createStaff() {
        Staff nurse = new Staff("Admin", "admin", "aDm1n", Role.NURSE);
        Staff medTech = new Staff("Apple Alligator", "medtech1", "mEdtEch", Role.MED_TECH);
        Staff careGiverOne = new Staff("Banana Bread", "caregiver1", "caregiver00", Role.CAREGIVER);
        Staff careGiverTwo = new Staff("Carrot Cake", "caregiver2", "caregiver00", Role.CAREGIVER);

        List<Staff> startingStaff = new ArrayList<>();
        startingStaff.add(nurse);
        startingStaff.add(medTech);
        startingStaff.add(careGiverOne);
        startingStaff.add(careGiverTwo);

        return startingStaff;
    }

    public static List<Resident> createResidents() {
        Resident resident = new Resident("Dragonfruit Dinner", "1948-12-04", "100");
        Resident residentTwo = new Resident("Flower Flour", "1958-09-24", "101");
        Resident residentThree = new Resident("Guava Gourmet", "1945-01-05", "102");
        Resident residentFour = new Resident("Hisbiscuss Hen", "1960-10-31", "103");

        List<Resident> startingResdients = new ArrayList<>();
        startingResdients.add(resident);
        startingResdients.add(residentTwo);
        startingResdients.add(residentThree);
        startingResdients.add(residentFour);

        return startingResdients;

    }

    public static List<Task> createTasks() {
        Task task = new Task("Make Bed", returnTime("2026-12-03T10:00:00"), true);
        Task taskTwo = new Task("Take to the dining room", returnTime("2026-12-03T17:00:00"), false);
        Task taskThree = new Task("Change clothing to night time clothes", returnTime("2026-12-03T21:00:00"), false);
        Task taskFour = new Task("Give resident 8oz of water", returnTime("2026-12-03T23:00:00"), false);

        List<Task> startingTasks = new ArrayList<>();
        startingTasks.add(task);
        startingTasks.add(taskTwo);
        startingTasks.add(taskThree);
        startingTasks.add(taskFour);

        return startingTasks;

    }

    public static List<Shift> createShifts(CareSystem sysyem) {
        Staff caregiverOne = sysyem.getStaff("caregiver1");
        Staff caregiverTwo = sysyem.getStaff("caregiver2");
        Shift eveningShift = new Shift(returnTime("2026-12-03T14:00:00"), returnTime("2026-12-03T22:00:00"),
                caregiverOne);
        Shift eveningShiftTwo = new Shift(returnTime("2026-12-03T14:00:00"), returnTime("2026-12-03T22:00:00"),
                caregiverTwo);

        List<Shift> startingShifts = new ArrayList<>();
        startingShifts.add(eveningShift);
        startingShifts.add(eveningShiftTwo);

        return startingShifts;

    }

    private static LocalDateTime returnTime(String time) {
        return LocalDateTime.parse(time);
    }
}