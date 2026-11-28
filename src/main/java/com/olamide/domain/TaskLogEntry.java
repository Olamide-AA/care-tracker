package main.java.com.olamide.domain;

import java.time.LocalDateTime;

public class TaskLogEntry {
    private TaskStatus oldStatus;
    private TaskStatus newStatus;
    private LocalDateTime time;
    private Staff staff;
    private String note;
    private ExcuseReason excuseReason;

}
