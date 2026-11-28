package main.java.com.olamide.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Task {
    private String description;
    private LocalDateTime dueTime;
    private boolean anytime;
    private TaskStatus taskStatus;
    private ExcuseReason excuseReason;
    private List<TaskLogEntry> history;

    public Task(String description, LocalDateTime dueTime, boolean anytime) {
        this.description = description;
        this.dueTime = dueTime;
        this.taskStatus = TaskStatus.PENDING;
        this.history = new List();

    }

    private void complete(Staff staff, LocalDateTime currentTime) {
        TaskStatus completed = TaskStatus.COMPLETED;
        this.taskStatus = completed;
    }

    public void refuse(Staff staff, LocalDateTime currentTime, String note) {
        TaskStatus refused = TaskStatus.REFUSED;
        this.taskStatus = refused;
    }

    public void excuse(Staff staff, LocalDateTime currentTime, ExcuseReason excuseReason) {
        TaskStatus excused = TaskStatus.EXCUSED;
        this.taskStatus = excused;
        this.excuseReason = excuseReason;
    }

    public void markMissed(LocalDateTime currentTime) {
        TaskStatus missed = TaskStatus.MISSED;
        this.taskStatus = missed;
    }

    public boolean isOverdue(LocalDateTime currentTime) {
        if (currentTime.isAfter(dueTime)) {
            return true;
        }
        return false;
    }

    public boolean canLog(LocalDateTime currentTime) {
        logTime = this.dueTime.minusHours(1);
        if (currentTime.isBefore(logTime)) {
            return false;
        }
        return true;
    }
}