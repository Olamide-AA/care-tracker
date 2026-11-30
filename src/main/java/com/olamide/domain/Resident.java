package main.java.com.olamide.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Resident {
    private String name;
    private LocalDate dob;
    private String roomNumber;
    private String location;
    private CareProfile CareProfile;
    private List<Task> tasks;
    private List<ResidentUpdate> updates;
    private List<Fall> falls;
    private List<Observation> observations;
    private List<ResidentRequest> requests;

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
    }

    public void logObservation(String text, Staff staff) {

    }

    public void logRequest(String text, Staff staff) {

    }

    public void updateLocation(String loc) {
        this.location = loc;
    }

    public List<ResidentUpdate> newUpdateFor(Staff staff) {
        List<ResidentUpdate> unacknowledgedUpdates = new List();
        for (ResidentUpdate update : updates) {
            if (!update.isAcknowleddgedBy(staff)) {
                unacknowledgedUpdates.add(update);
            }
        }
        return unacknowledgedUpdates;
    }
}
