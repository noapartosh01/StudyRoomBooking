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

    @Test
    void testIdenticalTimeRangesOverlap() {
        // Arrange
        LocalDate date = LocalDate.of(2027, 1, 10);
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(12, 0);
        Reservation reservation = new Reservation(
            "R1", "100000001", "1-101",
            date, start, end, 4
        );

        // Act
        boolean result = reservation.overlaps(
            "1-101", date, start, end
        );

        // Assert
        assertTrue(result);
    }

    @Test
    void testPartiallyOverlappingTimeRanges() {
        // Arrange
        LocalDate date = LocalDate.of(2027, 1, 10);
        Reservation reservation = new Reservation(
            "R1", "100000001", "1-101",
            date, LocalTime.of(10, 0), LocalTime.of(12, 0), 4
        );

        // Act
        boolean result = reservation.overlaps(
            "1-101", date, LocalTime.of(11, 0), LocalTime.of(13, 0)
        );

        // Assert
        assertTrue(result);
    }

    private static final LocalDate DATE = LocalDate.of(2027, 1, 10);

    private Reservation createReservation() {
        return new Reservation(
            "R1", "100000001", "1-101",
            DATE, LocalTime.of(10, 0), LocalTime.of(12, 0), 4
        );
    }

    @Test
    void testPartialOverlapFromTheStart() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );

        // Assert
        assertTrue(result);
    }

    @Test
    void testRequestContainsReservation() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE, LocalTime.of(9, 0), LocalTime.of(13, 0)
        );

        // Assert
        assertTrue(result);
    }

    @Test
    void testReservationContainsRequest() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE, LocalTime.of(10, 30), LocalTime.of(11, 30)
        );

        // Assert
        assertTrue(result);
    }

    @Test
    void testNonOverlappingTimeRanges() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE, LocalTime.of(14, 0), LocalTime.of(16, 0)
        );

        // Assert
        assertFalse(result);
    }

    @Test
    void testAdjacentTimeRangesDoNotOverlap() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean after = reservation.overlaps(
            "1-101", DATE, LocalTime.of(12, 0), LocalTime.of(14, 0)
        );
        boolean before = reservation.overlaps(
            "1-101", DATE, LocalTime.of(8, 0), LocalTime.of(10, 0)
        );

        // Assert
        assertFalse(after);
        assertFalse(before);
    }

    @Test
    void testDifferentRoomsDoNotOverlap() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-102", DATE, LocalTime.of(10, 0), LocalTime.of(12, 0)
        );

        // Assert
        assertFalse(result);
    }

    @Test
    void testDifferentDatesDoNotOverlap() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE.plusDays(1),
            LocalTime.of(10, 0), LocalTime.of(12, 0)
        );

        // Assert
        assertFalse(result);
    }

    @Test
    void testCancelledReservationIsInactive() {
        // Arrange
        Reservation reservation = createReservation();

        // Act
        reservation.cancel();

        // Assert
        assertFalse(reservation.isActive());
    }

    @Test
    void testCancelledReservationDoesNotBlockRoom() {
        // Arrange
        Reservation reservation = createReservation();
        reservation.cancel();

        // Act
        boolean result = reservation.overlaps(
            "1-101", DATE, LocalTime.of(10, 0), LocalTime.of(12, 0)
        );

        // Assert
        assertFalse(result);
    }
}
