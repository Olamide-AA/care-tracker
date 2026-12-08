package com.olamide.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Resident {
    private String name;
    private LocalDate dob;
    private String roomNumber;
    private String location;
    // private CareProfile CareProfile;
    private List<Task> tasks;
    private List<ResidentUpdate> updates;
    private List<Fall> falls;
    // private List<Observation> observations;
    // private List<ResidentRequest> requests;

    public Resident(String name, String dob, String roomNumber) {
        this.name = name;
        this.dob = LocalDate.parse(dob);
        this.roomNumber = roomNumber;
        this.tasks = new ArrayList<>();
        this.updates = new ArrayList<>();
        this.falls = new ArrayList<>();
    }

    public String getRoomNumber() {
        return this.roomNumber;
    }

    public List<Task> getDueTasks(LocalDateTime start, LocalDateTime end) {
        List<Task> dueTasks = new ArrayList<>();
        for (Task task : this.tasks) {
            if (task.isDue(start, end)) {
                dueTasks.add(task);
            }
        }
        return dueTasks;
    }

    public List<Task> getOverdueTasks(LocalDateTime now, LocalDateTime start, LocalDateTime end) {
        List<Task> overdueTasks = new ArrayList<>();
        for (Task task : this.tasks) {
            if (task.isOverdue(now, start, end)) {
                overdueTasks.add(task);
            }
        }
        return overdueTasks;
    }

    public List<Task> getMissedTasks() {
        List<Task> missedTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isMissed()) {
                missedTasks.add(task);
            }

        }
        return missedTasks;
    }

    public int returnDueTasksCount(LocalDateTime start, LocalDateTime end) {
        List<Task> dueTask = this.getDueTasks(start, end);
        return dueTask.size();
    }

    public int returnOverdueTasksCount(LocalDateTime now, LocalDateTime start, LocalDateTime end) {
        return this.getOverdueTasks(now, start, end).size();
    }

    public int returnMissedTasksCount() {
        return this.getMissedTasks().size();
    }

    public void updateLocation(String location) {
        this.location = location;
    }

    public void addTask(Task newTask, Staff staff)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        if (staff.isLoggedIn()) {
            if (staff.hasRole(Role.NURSE)) {
                for (Task task : tasks) {
                    if (task.equals(newTask)) {
                        throw new IllegalArgumentException("This same task exists already");
                    }
                }
                tasks.add(newTask);
                return;
            }
            throw new PermissionDeniedException("Only a nurse or medication aide can add tasks");
        }
        throw new NotLoggedInException("Must be logged in to add a task");

    }

    public void addUpdate(UpdateType type, String text, Staff staff, LocalDateTime now) {
        ResidentUpdate update = new ResidentUpdate(type, text, staff, now);
        updates.add(update);
    }

    public void recordFall(String note, Staff staff, LocalDateTime now) {
        Fall fall = new Fall(now, note, staff);
        falls.add(fall);
    }

    public void logObservation(String text, Staff staff) {

    }

    public void logRequest(String text, Staff staff) {

    }

    public List<ResidentUpdate> newUpdatesFor(Staff staff) {
        List<ResidentUpdate> unacknowledgedUpdates = new ArrayList<>();
        for (ResidentUpdate update : updates) {
            if (!update.isAcknowledgedBy(staff)) {
                unacknowledgedUpdates.add(update);
            }
        }
        return unacknowledgedUpdates;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((dob == null) ? 0 : dob.hashCode());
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
        Resident other = (Resident) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (dob == null) {
            if (other.dob != null)
                return false;
        } else if (!dob.equals(other.dob))
            return false;
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Task task : tasks) {
            sb.append(task).append("\n");
        }
        return "Resident{name:'" + this.name + "' dob:'" + this.dob + "' room:'" + this.roomNumber + "' at:'"
                + this.location + "'}\nTasks: Missed-" + "\n" + sb.toString();
    }
}
