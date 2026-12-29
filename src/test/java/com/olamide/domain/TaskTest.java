package com.olamide.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskTest {
    private Task task;
    private Task task2;
    private Staff staff;
    private Shift shift;
    private Shift shift2;

    @BeforeEach
    void setup() {
        task = new Task("Test task", LocalDateTime.of(2026, 12, 8, 22, 0), false);
        task2 = new Task("Test task 2", LocalDateTime.of(2026, 12, 8, 22, 0), true);
        staff = new Staff("Sandy Springs", "springs", "sspring", Role.CAREGIVER);
        shift = new Shift(LocalDateTime.of(2026, 12, 8, 22, 0), LocalDateTime.of(2026, 12, 9, 6, 0), staff);
        shift2 = new Shift(LocalDateTime.of(2026, 12, 8, 14, 0), LocalDateTime.of(2026, 12, 8, 22, 0), staff);
    }

    @Test
    void canCompleteCanLogNowTaskMoreThanAnHourBeforeDue() {
        task2.complete(staff, LocalDateTime.of(2026, 12, 8, 20, 59));
        assertEquals(true, task2.isCompleted());
    }

    @Test
    void cannotCompleteTaskMoreThanAnHourBeforeDue() {
        assertThrows(IllegalStateException.class, () -> task.complete(staff, LocalDateTime.of(2026, 12, 8, 20, 59)));
    }

    @Test
    void cannotExcuseTaskMoreThanAnHourBeforeDue() {
        assertThrows(IllegalStateException.class,
                () -> task.excuse(staff, LocalDateTime.of(2026, 12, 8, 20, 59), ExcuseReason.OUT_OF_FACILITY));
    }

    @Test
    void cannotRefuseTaskMoreThanAnHourBeforeDue() {
        assertThrows(IllegalStateException.class,
                () -> task.refuse(staff, LocalDateTime.of(2026, 12, 8, 20, 59), "Resident stated 'tired'"));
    }

    void canCompleteTaskExactlyOneHourBeforeDue() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 21, 0));
        assertTrue(task.isCompleted());
    }

    @Test
    void completeChangesStatustoCompleted() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertEquals(true, task.isCompleted());
    }

    @Test
    void excuseChangesStatustoExcuse() {
        task.excuse(staff, LocalDateTime.of(2026, 12, 8, 21, 00), ExcuseReason.OUT_OF_FACILITY);
        assertEquals(true, task.isExcused());
    }

    @Test
    void refuseChangesStatustoRefused() {
        task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "Resident stated 'tired'");
        assertEquals(true, task.isRefused());
    }

    @Test
    void markMissedChangesStatusToMissed() {
        task.markMissed(staff, LocalDateTime.of(2026, 12, 9, 6, 0));
        assertTrue(task.isMissed());
    }

    @Test
    void canCompleteExcusedTask() {
        task.excuse(staff, LocalDateTime.of(2026, 12, 8, 21, 00), ExcuseReason.OUT_OF_FACILITY);
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertTrue(task.isCompleted());
    }

    @Test
    void canCompleteRefusedTask() {
        task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "Resident stated 'tired'");
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 30));
        assertTrue(task.isCompleted());
    }

    @Test
    void canCompleteMissedTask() {
        task.markMissed(staff, LocalDateTime.of(2026, 12, 9, 6, 0));
        task.complete(staff, LocalDateTime.of(2026, 12, 9, 8, 0));
        assertTrue(task.isCompleted());
    }

    @Test
    void cannotCompleteTaskTwice() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertThrows(IllegalStateException.class, () -> task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0)));
    }

    @Test
    void cannotRefuseCompletedTask() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertThrows(IllegalStateException.class,
                () -> task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "refused"));
    }

    @Test
    void cannotExcuseCompletedTask() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertThrows(IllegalStateException.class,
                () -> task.excuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), ExcuseReason.APPOINTMENT));
    }

    @Test
    void cannotMarkCompletedTaskMissed() {
        task.complete(staff, LocalDateTime.of(2026, 12, 8, 22, 0));
        assertThrows(IllegalStateException.class,
                () -> task.markMissed(staff, LocalDateTime.of(2026, 12, 9, 6, 0)));
    }

    @Test
    void cannotExcuseRefusedTask() {
        task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "Resident stated 'tired'");
        assertThrows(IllegalStateException.class,
                () -> task.excuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), ExcuseReason.APPOINTMENT));
    }

    @Test
    void cannotMarkRefusedTaskMissed() {
        task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "Resident stated 'tired'");
        assertThrows(IllegalStateException.class,
                () -> task.markMissed(staff, LocalDateTime.of(2026, 12, 9, 6, 0)));
    }

    @Test
    void cannotRefuseExcusedTask() {
        task.excuse(staff, LocalDateTime.of(2026, 12, 8, 21, 00), ExcuseReason.OUT_OF_FACILITY);
        assertThrows(IllegalStateException.class,
                () -> task.refuse(staff, LocalDateTime.of(2026, 12, 8, 22, 0), "Resident stated 'tired'"));
    }

    @Test
    void taskIsDueAtRightShift() {
        assertEquals(true, task.isDue(LocalDateTime.of(2026, 12, 8, 16, 0), shift.getEnd()));
    }

    @Test
    void taskIsNotDueAtWrongShift() {
        assertEquals(false, task.isDue(LocalDateTime.of(2026, 12, 8, 16, 0), shift2.getEnd()));
    }

    @Test
    void taskIsOverdueAtRightTime() {
        assertEquals(true, task.isOverdue(LocalDateTime.of(2026, 12, 8, 22, 1), shift.getStart(), shift.getEnd()));
    }

    @Test
    void taskIsDueExactlyAtDueTime() {
        assertTrue(task.isDue(LocalDateTime.of(2026, 12, 8, 22, 0), shift.getEnd()));
    }

    @Test
    void taskIsNotOverdueExactlyAtDueTime() {
        assertFalse(task.isOverdue(LocalDateTime.of(2026, 12, 8, 22, 0), shift.getStart(), shift.getEnd()));
    }

    @Test
    void taskIsNotOverdueForShiftItDoesNotBelongTo() {
        assertFalse(task.isOverdue(LocalDateTime.of(2026, 12, 8, 23, 0), shift2.getStart(), shift2.getEnd()));
    }
}