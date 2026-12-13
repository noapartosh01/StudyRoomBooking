package com.studyroom.models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {

    private String id;
    private String userId;
    private String roomId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private int participants;
    private boolean cancelled;

    public Reservation() {
    }

    public Reservation(String id, String userId, String roomId,
                       LocalDate date, LocalTime startTime,
                       LocalTime endTime, int participants) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.participants = participants;
        this.cancelled = false;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getParticipants() {
        return participants;
    }

    public boolean isActive() {
        return !cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }

    public boolean overlaps(String roomId, LocalDate date,
                            LocalTime start, LocalTime end) {
        return isActive()
            && this.roomId.equals(roomId)
            && this.date.equals(date)
            && this.startTime.isBefore(end)
            && this.endTime.isAfter(start);
    }
}
