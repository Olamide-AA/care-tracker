package main.java.com.olamide.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Task {
    private String description;
    private LocalDateTime dueTime;
    private boolean anytime;
    private TaskStatus taskStatus;
    private List<TaskLogEntry> history;

    public Task(String description, LocalDateTime dueTime, boolean anytime) {
        this.description = description;
        this.dueTime = dueTime;
        this.taskStatus = TaskStatus.PENDING;
        this.history = new List();

    }

    private void complete(Staff staff, LocalDateTime currentTime) {
        TaskStatus oldStatus = this.taskStatus;
        TaskStatus completed = TaskStatus.COMPLETED;
        this.taskStatus = completed;
        TaskLogEntry entry = new TaskLogEntry(oldStatus, completed, currentTime, staff);
        history.add(entry);
    }

    public void refuse(Staff staff, LocalDateTime currentTime, String note) {
        TaskStatus oldStatus = this.taskStatus;
        TaskStatus refused = TaskStatus.REFUSED;
        this.taskStatus = refused;
        TaskLogEntry entry = new TaskLogEntry(oldStatus, refused, currentTime, staff, note);
        history.add(entry);
    }

    public void excuse(Staff staff, LocalDateTime currentTime, ExcuseReason excuseReason) {
        TaskStatus oldStatus = this.taskStatus;
        TaskStatus excused = TaskStatus.EXCUSED;
        this.taskStatus = excused;
        this.excuseReason = excuseReason;
        TaskLogEntry entry = new TaskLogEntry(oldStatus, excused, currentTime, staff, note);
        history.add(entry);

    }

    public void markMissed(LocalDateTime currentTime) {
        TaskStatus oldStatus = this.taskStatus;
        TaskStatus missed = TaskStatus.MISSED;
        this.taskStatus = missed;
        TaskLogEntry entry = new TaskLogEntry(oldStatus, missed, currentTime, staff, note);
        history.add(entry);

    }

    public boolean isOverdue(LocalDateTime currentTime) {
        if (currentTime.isAfter(dueTime)) {
            return true;
        }
        return false;
    }

    public boolean canLog(LocalDateTime currentTime) {
        if (anytime) {
            return true;
        }
        logTime = this.dueTime.minusHours(1);
        if (currentTime.isBefore(logTime)) {
            return false;
        }
        return true;
    }
}