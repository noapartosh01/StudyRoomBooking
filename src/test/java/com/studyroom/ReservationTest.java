package com.studyroom;

import com.studyroom.models.Reservation;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    @Test
    void testNewReservationStoresValuesAndIsActive() {
        // Arrange
        LocalDate date = LocalDate.of(2027, 1, 10);
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(12, 0);

        // Act
        Reservation reservation = new Reservation(
            "R1", "100000001", "1-101",
            date, start, end, 4
        );

        // Assert
        assertEquals("R1", reservation.getId());
        assertEquals("100000001", reservation.getUserId());
        assertEquals("1-101", reservation.getRoomId());
        assertEquals(date, reservation.getDate());
        assertEquals(start, reservation.getStartTime());
        assertEquals(end, reservation.getEndTime());
        assertEquals(4, reservation.getParticipants());
        assertTrue(reservation.isActive());
    }
}
