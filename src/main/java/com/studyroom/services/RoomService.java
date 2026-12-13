package com.studyroom.services;

import com.studyroom.models.Room;
import com.studyroom.models.User;
import com.studyroom.storage.DataStorage;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;

public class RoomService {

    private List<Room> rooms;
    private AuthService authService;
    private DataStorage storage;
    private String filePath;

    public RoomService(List<Room> rooms,
                       AuthService authService) {

        this.rooms = rooms;
        this.authService = authService;
    }

    public RoomService(List<Room> rooms,
                       AuthService authService,
                       DataStorage storage,
                       String filePath) {

        this.rooms = rooms;
        this.authService = authService;
        this.storage = storage;
        this.filePath = filePath;
    }

    public synchronized boolean addRoom(User user, Room room) {

        if (!authService.isAdmin(user)) {
            return false;
        }

        if (room == null ||
            room.getBuilding() == null ||
            room.getBuilding().isBlank() ||
            room.getRoomNumber() == null ||
            room.getRoomNumber().isBlank() ||
            !room.hasEnoughCapacity(1)) {

            return false;
        }

        for (Room existingRoom : rooms) {

            if (existingRoom.getBuilding().equals(room.getBuilding()) &&
                existingRoom.getRoomNumber().equals(room.getRoomNumber())) {

                return false;
            }
        }

        if (storage != null) {

            List<Room> updatedRooms = new ArrayList<>(rooms);
            updatedRooms.add(room);

            try {
                storage.save(filePath, updatedRooms);
            } catch (IOException e) {
                return false;
            }
        }

        rooms.add(room);
        return true;
    }
}