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

    public List<Task> getOverdueTasks() {
        LocalDateTime now = LocalDateTime.now();
        List<Task> overdueTasks = new ArrayList<>();
        for (Task task : this.tasks) {
            if (task.isOverdue(now)) {
                overdueTasks.add(task);
            }
        }
        return overdueTasks;
    }

    public void updateLocation(String location) {
        this.location = location;
    }

    public void addTask(Task task, Staff staff) {
        tasks.add(task);
    }

    public void addUpdate(UpdateType type, String text, Staff staff) {
        LocalDateTime currentTime = LocalDateTime.now();
        ResidentUpdate update = new ResidentUpdate(type, text, staff, currentTime);
        updates.add(update);
    }

    public void recordFall(String note, Staff staff) {
        LocalDateTime currentTime = LocalDateTime.now();
        Fall fall = new Fall(currentTime, note, staff);
        falls.add(fall);
    }

    public void logObservation(String text, Staff staff) {

    }

    public void logRequest(String text, Staff staff) {

    }

    public List<ResidentUpdate> newUpdateFor(Staff staff) {
        List<ResidentUpdate> unacknowledgedUpdates = new ArrayList<>();
        for (ResidentUpdate update : updates) {
            if (!update.isAcknowleddgedBy(staff)) {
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
        return "Resident{name:'" + this.name + "' dob:'" + this.dob + "' room:'" + this.roomNumber + "' at:'"
                + this.location + "'}";
    }
}
