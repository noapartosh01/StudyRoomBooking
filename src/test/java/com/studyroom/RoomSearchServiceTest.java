package com.studyroom;

import com.studyroom.models.Room;
import com.studyroom.models.Availability;
import com.studyroom.services.RoomSearchService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomSearchServiceTest {

    @Test
    public void testFindAvailableRoom() {

        Room room = new Room("1", "101", 10);
        LocalDate date = LocalDate.of(2026, 12, 20);

        Availability availability = new Availability(
            room, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );

        RoomSearchService service = new RoomSearchService();

        List<Room> result = service.search(
            List.of(room),
            List.of(availability),
            date,
            LocalTime.of(10, 0),
            LocalTime.of(12, 0),
            5
        );

        assertEquals(1, result.size());
        assertEquals(room, result.get(0));
    }

    @Test
    public void testRoomTooSmall() {

        Room room = new Room("1", "101", 10);
        LocalDate date = LocalDate.of(2026, 12, 20);

        Availability availability = new Availability(
            room, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );

        RoomSearchService service = new RoomSearchService();

        List<Room> result = service.search(
            List.of(room),
            List.of(availability),
            date,
            LocalTime.of(10, 0),
            LocalTime.of(12, 0),
            15
        );

        assertTrue(result.isEmpty());
    }

    @Test
    public void testRoomNotAvailable() {

        Room room = new Room("1", "101", 10);
        LocalDate date = LocalDate.of(2026, 12, 20);

        Availability availability = new Availability(
            room, date,
            LocalTime.of(8, 0),
            LocalTime.of(12, 0)
        );

        RoomSearchService service = new RoomSearchService();

        List<Room> result = service.search(
            List.of(room),
            List.of(availability),
            date,
            LocalTime.of(13, 0),
            LocalTime.of(15, 0),
            5
        );

        assertTrue(result.isEmpty());
    }

    @Test
    public void testSearchMultipleRooms() {

        Room room1 = new Room("1", "101", 5);
        Room room2 = new Room("1", "102", 20);

        LocalDate date = LocalDate.of(2026, 12, 20);

        Availability a1 = new Availability(
            room1, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );

        Availability a2 = new Availability(
            room2, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );

        RoomSearchService service = new RoomSearchService();

        List<Room> result = service.search(
            List.of(room1, room2),
            List.of(a1, a2),
            date,
            LocalTime.of(10, 0),
            LocalTime.of(12, 0),
            10
        );

        assertEquals(1, result.size());
        assertEquals(room2, result.get(0));
    }

    @Test
    public void testSameRoomNumberDifferentBuildings() {

        Room room1 = new Room("1", "101", 10);
        Room room2 = new Room("2", "101", 10);

        LocalDate date = LocalDate.of(2026, 12, 20);

        Availability availability = new Availability(
            room2, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );

        RoomSearchService service = new RoomSearchService();

        List<Room> result = service.search(
            List.of(room1, room2),
            List.of(availability),
            date,
            LocalTime.of(10, 0),
            LocalTime.of(12, 0),
            5
        );

        assertEquals(1, result.size());
        assertEquals(room2, result.get(0));
    }
}