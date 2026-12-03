package com.olamide.domain;

import java.time.LocalDateTime;

public class Fall {
    private LocalDateTime time;
    private String note;
    private Staff staff;

    public Fall(LocalDateTime time, String note, Staff staff) {
        this.time = time;
        this.note = note;
        this.staff = staff;
    }

    @Override
    public String toString() {
        return "Fall {time:" + this.time + " note:" + this.note + " staff:" + this.staff + "}";
    }
}
