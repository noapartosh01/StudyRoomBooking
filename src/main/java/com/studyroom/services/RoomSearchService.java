package com.studyroom.services;

import com.studyroom.models.Room;
import com.studyroom.models.Availability;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

public class RoomSearchService {

    public List<Room> search(
            List<Room> rooms,
            List<Availability> availabilities,
            LocalDate date,
            LocalTime start,
            LocalTime end,
            int participants) {

        List<Room> result = new ArrayList<>();

        for (Room room : rooms) {

            if (room.hasEnoughCapacity(participants)) {

                for (Availability availability : availabilities) {

                    Room availableRoom = availability.getRoom();

                    if (room.getBuilding().equals(availableRoom.getBuilding())
                        && room.getRoomNumber().equals(availableRoom.getRoomNumber())
                        && availability.contains(date, start, end)) {

                        result.add(room);
                        break;
                    }
                }
            }
        }

        return result;
    }
}