package com.studyroom;

import com.studyroom.models.Room;
import com.studyroom.models.User;
import com.studyroom.models.Role;
import com.studyroom.services.AuthService;
import com.studyroom.services.RoomService;

import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class RoomServiceTest {

    private User admin;
    private User student;
    private List<Room> rooms;
    private RoomService service;

    @BeforeEach
    public void setUp() {

        admin = new User(
            "Noa", "Cohen", "123",
            "admin@test.com", Role.ADMIN
        );

        student = new User(
            "Dan", "Cohen", "456",
            "student@test.com", Role.STUDENT
        );

        AuthService authService =
            new AuthService(List.of(admin, student));

        rooms = new ArrayList<>();

        service = new RoomService(rooms, authService);
    }

    @Test
    public void testAdminCanAddRoom() {

        Room room = new Room("1", "101", 20);

        assertTrue(service.addRoom(admin, room));
        assertEquals(1, rooms.size());
    }

    @Test
    public void testStudentCannotAddRoom() {

        Room room = new Room("1", "101", 20);

        assertFalse(service.addRoom(student, room));
        assertTrue(rooms.isEmpty());
    }

    @Test
    public void testCannotAddDuplicateRoom() {

        Room room1 = new Room("1", "101", 20);
        Room room2 = new Room("1", "101", 30);

        assertTrue(service.addRoom(admin, room1));
        assertFalse(service.addRoom(admin, room2));
        assertEquals(1, rooms.size());
    }

    @Test
    public void testSameRoomNumberDifferentBuildings() {

        Room room1 = new Room("1", "101", 20);
        Room room2 = new Room("2", "101", 20);

        assertTrue(service.addRoom(admin, room1));
        assertTrue(service.addRoom(admin, room2));
        assertEquals(2, rooms.size());
    }

    @Test
    public void testInvalidCapacity() {

        assertFalse(service.addRoom(admin,
            new Room("1", "101", 0)));

        assertFalse(service.addRoom(admin,
            new Room("1", "102", -5)));

        assertTrue(rooms.isEmpty());
    }

    @Test
    public void testInvalidRoomDetails() {

        assertFalse(service.addRoom(admin,
            new Room("", "101", 20)));

        assertFalse(service.addRoom(admin,
            new Room("1", "", 20)));

        assertTrue(rooms.isEmpty());
    }

    @Test
    public void testNullRoomDetails() {

        assertFalse(service.addRoom(admin, null));

        assertFalse(service.addRoom(admin,
            new Room(null, "101", 20)));

        assertFalse(service.addRoom(admin,
            new Room("1", null, 20)));

        assertTrue(rooms.isEmpty());
    }

    @Test
    public void testUnauthenticatedUser() {

        assertFalse(service.addRoom(null,
            new Room("1", "101", 20)));

        assertTrue(rooms.isEmpty());
    }
}