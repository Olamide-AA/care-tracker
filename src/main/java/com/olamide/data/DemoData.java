package com.olamide.data;

import java.time.LocalDateTime;
import java.util.List;

import com.olamide.domain.CareSystem;
import com.olamide.domain.Resident;
import com.olamide.domain.ResidentUpdate;
import com.olamide.domain.Shift;
import com.olamide.domain.Staff;
import com.olamide.domain.Task;
import com.olamide.domain.UpdateType;

/** Loads fictional demo shifts, tasks, updates and assignments into the system. */
public final class DemoData {

    private DemoData() {
    }

    public static void load(CareSystem system) {
        try {
            Staff admin = system.login("admin", "aDm1n");

            List<Shift> shifts = SeedData.createShifts(system);
            for (Shift s : shifts) {
                system.addShift(s, admin);
            }

            Resident r = system.getResident("100");
            r.addTask(new Task("Make Bed", time("2026-12-03T10:00:00"), true), admin);
            r.addTask(new Task("Take to the dining room", time("2026-12-03T17:00:00"), false), admin);
            r.addTask(new Task("Change clothing to night time clothes", time("2026-12-03T21:00:00"), false), admin);
            r.addTask(new Task("Give resident 8oz of water", time("2026-12-03T23:59:00"), false), admin);

            r.addUpdate(new ResidentUpdate(UpdateType.INSTRUCTION, "Learn how resident's purewick works",
                    admin, time("2026-12-03T14:30:00")));
            r.addUpdate(new ResidentUpdate(UpdateType.PROFILE_CHANGE, "Resident is now strictly on liquid diet",
                    admin, time("2026-12-03T14:30:00")));

            system.assignResident(time("2026-12-03T14:00:00"), time("2026-12-03T22:00:00"),
                    "caregiver1", "100", admin);

            system.logout(admin);
        } catch (Exception e) {
            throw new IllegalStateException("Demo data failed to load: " + e.getMessage(), e);
        }
    }

    private static LocalDateTime time(String iso) {
        return LocalDateTime.parse(iso);
    }
}
