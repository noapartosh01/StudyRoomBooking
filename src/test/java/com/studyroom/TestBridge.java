package com.studyroom;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface TestBridge {

    // User authentication
    boolean login(String id, String email);

    // Story 1 - Find available rooms
    List<String> findAvailableRooms(
        LocalDate date, LocalTime start,
        LocalTime end, int participants);

    // Story 2 - Reserve a room
    boolean reserveRoom(
        String roomId, LocalDate date,
        LocalTime start, LocalTime end,
        int participants);

    // Story 3 - View and cancel reservations
    List<String> getMyReservations();

    boolean cancelReservation(String reservationId);

    // Story 4 - Waiting list
    boolean joinWaitingList(
        String roomId, LocalDate date,
        LocalTime start, LocalTime end);

    // Story 5 - Add a room
    boolean addRoom(
        String building, String roomNumber,
        int capacity);

    // Story 6 - Set room availability
    boolean setAvailability(
        String roomId, LocalDate date,
        LocalTime start, LocalTime end);

    // Reset test data
    void resetData();
}