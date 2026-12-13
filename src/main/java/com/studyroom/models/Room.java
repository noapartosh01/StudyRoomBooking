package com.studyroom.models;

public class Room {

    private String building;
    private String roomNumber;
    private int capacity;

    public Room() {
    }

    public Room(String building, String roomNumber, int capacity) {
        this.building = building;
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }

    public boolean hasEnoughCapacity(int participants) {
        return capacity >= participants;
    }

    public String getBuilding() {
        return building;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }
}