package com.olamide.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Task {
    private String description;
    private LocalDateTime dueTime;
    private boolean canLogNow;
    private TaskStatus taskStatus;
    private List<TaskLogEntry> history;

    public Task(String description, LocalDateTime dueTime, boolean canLogNow) {
        this.description = description;
        this.dueTime = dueTime;
        this.taskStatus = TaskStatus.PENDING;
        this.history = new ArrayList<>();
        this.canLogNow = canLogNow;

    }

    public void complete(Staff staff, LocalDateTime now) throws IllegalStateException {
        TaskStatus oldStatus = this.taskStatus;
        if (!(oldStatus.equals(TaskStatus.COMPLETED))) {
            if (this.canLog(now)) {
                TaskStatus completed = TaskStatus.COMPLETED;
                this.taskStatus = completed;
                TaskLogEntry entry = new TaskLogEntry(oldStatus, completed, now, staff);
                history.add(entry);
                return;
            }
            throw new IllegalStateException("Cannot log a task until an hour before due time");
        }
        throw new IllegalStateException("Cannot change status of task to completed");
    }

    public void refuse(Staff staff, LocalDateTime now, String note) throws IllegalStateException {
        TaskStatus oldStatus = this.taskStatus;
        if (oldStatus.equals(TaskStatus.PENDING)) {
            if (this.canLog(now)) {
                TaskStatus refused = TaskStatus.REFUSED;
                this.taskStatus = refused;
                TaskLogEntry entry = new TaskLogEntry(oldStatus, refused, now, staff, note, null);
                history.add(entry);
                return;
            }
            throw new IllegalStateException("Cannot log a task until an hour before due time");

        }
        throw new IllegalStateException("Cannot change status of task to refused");

    }

    public void excuse(Staff staff, LocalDateTime now, ExcuseReason excuseReason) throws IllegalStateException {
        TaskStatus oldStatus = this.taskStatus;
        if (oldStatus.equals(TaskStatus.PENDING)) {
            if (this.canLog(now)) {
                TaskStatus excused = TaskStatus.EXCUSED;
                this.taskStatus = excused;
                TaskLogEntry entry = new TaskLogEntry(oldStatus, excused, now, staff, null, excuseReason);
                history.add(entry);
                return;
            }
            throw new IllegalStateException("Cannot log a task until an hour before due time");

        }
        throw new IllegalStateException("Cannot change status of task to excused");

    }

    public void markMissed(Staff staff, LocalDateTime now) throws IllegalStateException {
        TaskStatus oldStatus = this.taskStatus;
        if (oldStatus.equals(TaskStatus.PENDING)) {
            TaskStatus missed = TaskStatus.MISSED;
            this.taskStatus = missed;
            TaskLogEntry entry = new TaskLogEntry(oldStatus, missed, now, staff, null, null);
            history.add(entry);
            return;
        }
        throw new IllegalStateException("Cannot change status of task to missed");

    }

    public boolean isDue(LocalDateTime now, LocalDateTime end) {
        if (this.taskStatus.equals(TaskStatus.PENDING)) {
            if (!(now.isAfter(dueTime)) && dueTime.isBefore(end)) {
                return true;
            }
        }

        return false;
    }

    public boolean isOverdue(LocalDateTime now, LocalDateTime start, LocalDateTime end) {
        if (this.taskStatus.equals(TaskStatus.PENDING)) {
            if (!(dueTime.isBefore(start)) && (dueTime.isBefore(end)) && now.isAfter(dueTime)) {
                return true;
            }
        }

        return false;
    }

    public boolean isCompleted() {
        if (this.taskStatus.equals(TaskStatus.COMPLETED)) {
            return true;
        }
        return false;
    }

    public boolean isExcused() {
        if (this.taskStatus.equals(TaskStatus.EXCUSED)) {
            return true;
        }
        return false;
    }

    public boolean isRefused() {
        if (this.taskStatus.equals(TaskStatus.REFUSED)) {
            return true;
        }
        return false;
    }

    public boolean isMissed() {
        if (this.taskStatus.equals(TaskStatus.MISSED)) {
            return true;
        }
        return false;
    }

    private boolean canLog(LocalDateTime now) {
        if (canLogNow) {
            return true;
        }
        LocalDateTime logTime = this.dueTime.minusHours(1);
        if (now.isBefore(logTime)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((description == null) ? 0 : description.hashCode());
        result = prime * result + ((dueTime == null) ? 0 : dueTime.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Task other = (Task) obj;
        if (description == null) {
            if (other.description != null)
                return false;
        } else if (!description.equals(other.description))
            return false;
        if (dueTime == null) {
            if (other.dueTime != null)
                return false;
        } else if (!dueTime.equals(other.dueTime))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Task [description=" + description + ", dueTime=" + dueTime + ", canLogNow=" + canLogNow
                + ", taskStatus="
                + taskStatus + ", history=" + history + "]";
    }
}