package com.studyroom;

import com.studyroom.models.Room;
import com.studyroom.models.Availability;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class AvailabilityTest {

    private Availability availability;
    private LocalDate date;

    @BeforeEach
    public void setUp() {
        Room room = new Room("1", "101", 10);
        date = LocalDate.of(2026, 12, 20);

        availability = new Availability(
            room, date,
            LocalTime.of(8, 0),
            LocalTime.of(16, 0)
        );
    }

    @Test
    public void testInsideAvailability() {
        assertTrue(availability.contains(
            date, LocalTime.of(10, 0),
            LocalTime.of(12, 0)));
    }

    @Test
    public void testBeforeAvailability() {
        assertFalse(availability.contains(
            date, LocalTime.of(7, 0),
            LocalTime.of(10, 0)));
    }

    @Test
    public void testAfterAvailability() {
        assertFalse(availability.contains(
            date, LocalTime.of(14, 0),
            LocalTime.of(17, 0)));
    }

    @Test
    public void testExactAvailability() {
        assertTrue(availability.contains(
            date, LocalTime.of(8, 0),
            LocalTime.of(16, 0)));
    }

    @Test
    public void testDifferentDate() {
        assertFalse(availability.contains(
            date.plusDays(1), LocalTime.of(10, 0),
            LocalTime.of(12, 0)));
    }
}