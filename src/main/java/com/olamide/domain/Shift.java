package com.olamide.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shift {
    private LocalDateTime start;
    private LocalDateTime end;
    private Staff caregiver;
    private List<Resident> residents;

    public Shift(LocalDateTime start, LocalDateTime end, Staff caregiver) throws IllegalArgumentException {

        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End time cannot be earlier than start time");
        }

        this.start = start;
        this.end = end;
        this.caregiver = caregiver;
        residents = new ArrayList<>();
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public Staff getCaregiver() {
        return caregiver;
    }

    public void assignResident(Resident r, Staff by)
            throws IllegalArgumentException, PermissionDeniedException, NotLoggedInException {
        if (by.isLoggedIn()) {
            if (by.hasRole(Role.NURSE)) {
                if (residents.contains(r)) {
                    throw new IllegalArgumentException("Resident already assigned to shift");
                }
                residents.add(r);
                return;
            }
            throw new PermissionDeniedException("Only a nurse can assign resident");

        }
        throw new NotLoggedInException("Must be logged in to assign resident to a shift");

    }

    public List<Resident> getAssignedResidents() {
        return Collections.unmodifiableList(residents);
    }

    public List<Task> getOverdueTasks(LocalDateTime now) {
        LocalDateTime start = this.getStart();
        LocalDateTime end = this.getEnd();
        List<Task> overdueTasks = new ArrayList<>();
        for (Resident resident : residents) {
            overdueTasks.addAll(resident.getOverdueTasks(now, start, end));
        }
        return overdueTasks;
    }

    public List<String> getResidentsTaskCount(LocalDateTime now) {
        List<String> taskCountString = new ArrayList<>();
        LocalDateTime start = this.getStart();
        LocalDateTime end = this.getEnd();
        for (Resident r : residents) {
            StringBuilder sb = new StringBuilder();
            sb.append("Rm").append(r.getRoomNumber()).append("-").append("Due:").append(r.returnDueTasksCount(now, end))
                    .append(" Overdue:")
                    .append(r.returnOverdueTasksCount(now, start, end)).append(" Missed:")
                    .append(r.returnMissedTasksCount());
            taskCountString.add(sb.toString());
        }
        return taskCountString;
    }

    public void endShift(LocalDateTime now) throws IllegalStateException {
        if (now.isBefore(this.end)) {
            throw new IllegalStateException("Cannot end ongoing shift");
        }
        List<Task> overdueTasks = this.getOverdueTasks(now);
        for (Task overdueTask : overdueTasks) {
            overdueTask.markMissed(this.caregiver, now);
        }

    }

    public String handOffSummary() {
        return "";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((start == null) ? 0 : start.hashCode());
        result = prime * result + ((end == null) ? 0 : end.hashCode());
        result = prime * result + ((caregiver == null) ? 0 : caregiver.hashCode());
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
        Shift other = (Shift) obj;
        if (start == null) {
            if (other.start != null)
                return false;
        } else if (!start.equals(other.start))
            return false;
        if (end == null) {
            if (other.end != null)
                return false;
        } else if (!end.equals(other.end))
            return false;
        if (caregiver == null) {
            if (other.caregiver != null)
                return false;
        } else if (!caregiver.equals(other.caregiver))
            return false;
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Resident resident : this.residents) {
            sb.append(resident).append("\n");
        }

        return "Shift:" + this.start + " - " + this.end + "\n\n Caregiver: " + caregiver.getName()
                + "\n\n Assigned Residents \n" + sb.toString();
    }
}
