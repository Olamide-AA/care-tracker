package main.java.com.olamide.domain;

import java.time.LocalDateTime;

public class TaskLogEntry {
    private TaskStatus oldStatus;
    private TaskStatus newStatus;
    private LocalDateTime time;
    private Staff staff;
    private String note;
    private ExcuseReason excuseReason;

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime currentTime, Staff staff) {
        this(oldStatus, newStatus, currentTime, staff, null, null);
    }

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime currentTime, Staff staff,
            ExcuseReason reason) {
        this.excuseReason = reason;
        this(oldStatus, newStatus, currentTime, staff, null, reason);

    }

    public TaskLogEntry(TaskStatus oldStatus, TaskStatus newStatus, LocalDateTime currentTime, Staff staff,
            String note, ExcuseReason reason) {
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.time = currentTime;
        this.staff = staff;
        this.note = note;
        this.excuseReason = null;

    }

}
