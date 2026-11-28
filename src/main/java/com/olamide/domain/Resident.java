package main.java.com.olamide.domain;

import java.time.LocalDate;
import java.util.List;

public class Resident {
    private String name;
    private LocalDate dob;
    private String roomNumber;
    private CareProfile CareProfile;
    private List<Task> tasks;
    private List<ResidentUpdate> updates;
    private List<Fall> falls;
    private List<Observation> observations;
    private List<ResidentRequest> requests;

}
