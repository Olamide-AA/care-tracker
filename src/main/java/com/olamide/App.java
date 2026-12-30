package com.olamide;

import java.time.LocalDateTime;
import java.util.List;

import com.olamide.data.SeedData;

import com.olamide.domain.CareSystem;
import com.olamide.domain.InvalidCredentialException;
import com.olamide.domain.NotLoggedInException;
import com.olamide.domain.PermissionDeniedException;
import com.olamide.domain.Shift;
import com.olamide.domain.Staff;
import com.olamide.domain.Task;
import com.olamide.domain.Resident;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {

        CareSystem system = new CareSystem(SeedData.createStaff(), SeedData.createResidents());
        List<Shift> shifts = SeedData.createShifts(system);

        try {
            Staff admin = system.login("admin", "aDm1n");

            for (Shift s : shifts) {
                system.addShift(s, admin);
            }

            Resident r = system.getResident("100");
            Task task = new Task("Make Bed", returnTime("2026-12-03T10:00:00"), true);
            Task taskTwo = new Task("Take to the dining room", returnTime("2026-12-03T17:00:00"), false);
            Task taskThree = new Task("Change clothing to night time clothes", returnTime("2026-12-03T21:00:00"),
                    false);
            Task taskFour = new Task("Give resident 8oz of water", returnTime("2026-12-03T23:00:00"), false);
            r.addTask(task, admin);
            r.addTask(taskTwo, admin);
            r.addTask(taskThree, admin);
            r.addTask(taskFour, admin);
            taskTwo.markMissed(admin, LocalDateTime.now());

            system.assignResident(returnTime("2026-12-03T14:00:00"), returnTime("2026-12-03T22:00:00"), "caregiver1",
                    "100", admin);

            system.login("caregiver1", "caregiver00");
            Shift s = system.getShift(returnTime("2026-12-03T16:00:00"), "caregiver1", admin);
            System.out.println(s);
            System.out.println(s.getResidentsTaskCount(returnTime("2026-12-03T16:00:00")));

            // System.out.println(system);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InvalidCredentialException e) {
            System.out.println(e.getMessage());
        } catch (NotLoggedInException e) {
            System.out.println(e.getMessage());
        } catch (PermissionDeniedException e) {
            System.out.println(e.getMessage());
        }

    }

    private static LocalDateTime returnTime(String time) {
        return LocalDateTime.parse(time);
    }

}
