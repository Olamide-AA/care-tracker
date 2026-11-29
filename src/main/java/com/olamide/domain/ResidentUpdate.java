package main.java.com.olamide.domain;

import java.time.LocalDateTime;

public class ResidentUpdate {
    private UpdateType type;
    private String text;
    private Staff createdBy;
    private LocalDateTime createdAt;
    private List<Staff> acknowledgedby;

    public ResidentUpdate(UpdateType type, String text, Staff createdBy, LocalDateTime createdAt) {
        this.type = type;
        this.text = text;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.acknowledgedby = new List();
    }

    public void acknnowledge(Staff staff) {
        acknowledgedby.add(staff);
    }

    public boolean isAcknowleddgedBy(Staff staff) {
        if (acknowledgedby.contains(staff)) {
            return true;
        }
        return false;
    }

}
