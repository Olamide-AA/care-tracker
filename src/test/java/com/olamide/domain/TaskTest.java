package com.olamide.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskTest {

    // Task due at 10 PM on Dec 8
    private static final LocalDateTime DUE = LocalDateTime.of(2026, 12, 8, 22, 0);

    // Completion window opens 1 hour before the due time
    private static final LocalDateTime WINDOW_OPENS = DUE.minusHours(1); // 9:00 PM
    private static final LocalDateTime TOO_EARLY = WINDOW_OPENS.minusMinutes(1); // 8:59 PM

    // Evening shift (2 PM - 10 PM) and night shift (10 PM - 6 AM)
    private static final LocalDateTime EVENING_START = LocalDateTime.of(2026, 12, 8, 14, 0);
    private static final LocalDateTime EVENING_END = DUE; // 10 PM
    private static final LocalDateTime NIGHT_START = DUE; // 10 PM
    private static final LocalDateTime NIGHT_END = LocalDateTime.of(2026, 12, 9, 6, 0);

    private Task task; // timed task: can only be logged from 1 hour before it's due
    private Task earlyTask; // canLogNow task: can be logged any time
    private Staff staff;

    @BeforeEach
    void setup() {
        task = new Task("Change into night clothes", DUE, false);
        earlyTask = new Task("Make bed", DUE, true);
        staff = new Staff("Sandy Springs", "springs", "sspring", Role.CAREGIVER);
    }

    // ---------- Completion window ----------

    @Test
    void cannotCompleteTimedTaskBeforeWindowOpens() {
        assertThrows(IllegalStateException.class, () -> task.complete(staff, TOO_EARLY));
    }

    @Test
    void canCompleteTimedTaskExactlyWhenWindowOpens() {
        task.complete(staff, WINDOW_OPENS);
        assertTrue(task.isCompleted());
    }

    @Test
    void canCompleteCanLogNowTaskBeforeWindowOpens() {
        earlyTask.complete(staff, TOO_EARLY);
        assertTrue(earlyTask.isCompleted());
    }

    @Test
    void canCompleteTaskAfterDueTime() {
        task.complete(staff, DUE.plusHours(2));
        assertTrue(task.isCompleted());
    }

    @Test
    void cannotExcuseTimedTaskBeforeWindowOpens() {
        assertThrows(IllegalStateException.class,
                () -> task.excuse(staff, TOO_EARLY, ExcuseReason.OUT_OF_FACILITY));
    }

    @Test
    void cannotRefuseTimedTaskBeforeWindowOpens() {
        assertThrows(IllegalStateException.class,
                () -> task.refuse(staff, TOO_EARLY, "Resident stated 'tired'"));
    }

    // ---------- State changes from Pending ----------

    @Test
    void completeChangesStatusToCompleted() {
        task.complete(staff, DUE);
        assertTrue(task.isCompleted());
    }

    @Test
    void refuseChangesStatusToRefused() {
        task.refuse(staff, DUE, "Resident stated 'tired'");
        assertTrue(task.isRefused());
    }

    @Test
    void excuseChangesStatusToExcused() {
        task.excuse(staff, DUE, ExcuseReason.OUT_OF_FACILITY);
        assertTrue(task.isExcused());
    }

    @Test
    void markMissedChangesStatusToMissed() {
        task.markMissed(staff, NIGHT_END);
        assertTrue(task.isMissed());
    }

    // ---------- Allowed transitions after the first log ----------

    @Test
    void refusedTaskCanStillBeCompleted() {
        task.refuse(staff, DUE, "Resident stated 'tired'");
        task.complete(staff, DUE.plusMinutes(30));
        assertTrue(task.isCompleted());
    }

    @Test
    void excusedTaskCanStillBeCompleted() {
        task.excuse(staff, DUE, ExcuseReason.APPOINTMENT);
        task.complete(staff, DUE.plusHours(1));
        assertTrue(task.isCompleted());
    }

    @Test
    void missedTaskCanStillBeCompletedByALaterShift() {
        task.markMissed(staff, NIGHT_END);
        task.complete(staff, NIGHT_END.plusHours(2));
        assertTrue(task.isCompleted());
    }

    // ---------- Transitions that must be rejected ----------

    @Test
    void cannotCompleteTaskTwice() {
        task.complete(staff, DUE);
        assertThrows(IllegalStateException.class, () -> task.complete(staff, DUE));
    }

    @Test
    void cannotRefuseCompletedTask() {
        task.complete(staff, DUE);
        assertThrows(IllegalStateException.class,
                () -> task.refuse(staff, DUE, "Resident stated 'tired'"));
    }

    @Test
    void cannotExcuseCompletedTask() {
        task.complete(staff, DUE);
        assertThrows(IllegalStateException.class,
                () -> task.excuse(staff, DUE, ExcuseReason.HOSPITAL));
    }

    @Test
    void cannotMarkCompletedTaskMissed() {
        task.complete(staff, DUE);
        assertThrows(IllegalStateException.class, () -> task.markMissed(staff, NIGHT_END));
    }

    // ---------- isDue: which shift a task belongs to ----------

    @Test
    void tenPmTaskIsDueInNightShift() {
        assertTrue(task.isDue(NIGHT_START, NIGHT_END));
    }

    @Test
    void tenPmTaskIsNotDueInEveningShift() {
        // During the evening shift, a 10 PM task belongs to the next shift
        LocalDateTime fourPm = LocalDateTime.of(2026, 12, 8, 16, 0);
        assertFalse(task.isDue(fourPm, EVENING_END));
    }

    @Test
    void completedTaskIsNotDue() {
        task.complete(staff, DUE);
        assertFalse(task.isDue(NIGHT_START, NIGHT_END));
    }

    // ---------- isOverdue ----------

    @Test
    void taskIsNotOverdueExactlyAtDueTime() {
        assertFalse(task.isOverdue(DUE, NIGHT_START, NIGHT_END));
    }

    @Test
    void taskIsOverdueOneMinuteAfterDueTime() {
        assertTrue(task.isOverdue(DUE.plusMinutes(1), NIGHT_START, NIGHT_END));
    }

    @Test
    void taskIsNotOverdueForAShiftItDoesNotBelongTo() {
        // At 11 PM the 10 PM task is late, but not for the evening shift (2-10 PM)
        assertFalse(task.isOverdue(DUE.plusHours(1), EVENING_START, EVENING_END));
    }

    @Test
    void completedTaskIsNotOverdue() {
        task.complete(staff, DUE);
        assertFalse(task.isOverdue(DUE.plusHours(1), NIGHT_START, NIGHT_END));
    }
}
