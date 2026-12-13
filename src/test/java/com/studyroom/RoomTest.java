package com.studyroom;

import com.studyroom.models.Room;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    public void testEnoughCapacity() {
        Room room = new Room("1", "101", 10);
        assertTrue(room.hasEnoughCapacity(5));
    }

    @Test
    public void testNotEnoughCapacity() {
        Room room = new Room("1", "101", 10);
        assertFalse(room.hasEnoughCapacity(15));
    }

    @Test
    public void testExactCapacity() {
        Room room = new Room("1", "101", 10);
        assertTrue(room.hasEnoughCapacity(10));
    }
}