package com.olamide.domain;

import java.time.LocalDateTime;

public class TaskLogEntry {
    private TaskStatus oldStatus;
    private TaskStatus newStatus;
    private LocalDateTime time;
    private Staff staff;
    private String note;
    private ExcuseReason excuseReason;

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime now, Staff staff) {
        this(oldStatus, newStatus, now, staff, null, null);
    }

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime now, Staff staff,
            ExcuseReason reason) {
        this(oldStatus, newStatus, now, staff, null, reason);

    }

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime now, Staff staff,
            String note, ExcuseReason reason) {
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.time = now;
        this.staff = staff;
        this.note = note;
        this.excuseReason = reason;

    }

    @Override
    public String toString() {
        return "TaskLogEntry [oldStatus=" + oldStatus + ", newStatus=" + newStatus + ", time=" + time + ", staff="
                + staff + ", note=" + note + ", excuseReason=" + excuseReason + "]";
    }

}
