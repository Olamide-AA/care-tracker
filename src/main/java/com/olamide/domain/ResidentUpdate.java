package com.olamide.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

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
        this.acknowledgedby = new ArrayList<>();
    }

    public void acknowledge(Staff staff) {
        acknowledgedby.add(staff);
    }

    public boolean isAcknowledgedBy(Staff staff) {
        if (acknowledgedby.contains(staff)) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ResidentUpdate [type=" + type + ", text=" + text + ", createdBy=" + createdBy + ", createdAt="
                + createdAt + ", acknowledgedby=" + acknowledgedby + "]";
    }

}
