package com.studyroom.models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Availability {

    private Room room;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    public Availability(Room room, LocalDate date,
                        LocalTime startTime, LocalTime endTime) {
        this.room = room;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean contains(LocalDate requestedDate,
                        LocalTime start, LocalTime end) {

    return date.equals(requestedDate)
        && start.isBefore(end)
        && !start.isBefore(startTime)
        && !end.isAfter(endTime);
}
    public Room getRoom() {
    return room;
    }
}