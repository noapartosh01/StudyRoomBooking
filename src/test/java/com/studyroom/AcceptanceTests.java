package com.studyroom;

import java.util.concurrent.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@Disabled("Waiting for API integration")
public class AcceptanceTests {

    private TestBridge bridge;

    private final LocalDate date =
        LocalDate.of(2027, 1, 10);

    private final LocalTime start =
        LocalTime.of(10, 0);

    private final LocalTime end =
        LocalTime.of(12, 0);

    // Story 1 - Happy scenario
    @Test
    void findAvailableRoom() {
        List<String> rooms =
            bridge.findAvailableRooms(date, start, end, 4);

        assertTrue(rooms.contains("1-101"));
    }

    // Story 1 - Occupied room
    @Test
    void occupiedRoomNotReturned() {
        List<String> rooms =
            bridge.findAvailableRooms(date, start, end, 4);

        assertFalse(rooms.contains("1-102"));
    }

    // Story 1 - Insufficient capacity
    @Test
    void roomCapacityTooSmall() {
        List<String> rooms =
            bridge.findAvailableRooms(date, start, end, 20);

        assertFalse(rooms.contains("1-101"));
    }

    // Story 1 - Outside availability
    @Test
    void roomOutsideAvailability() {
        List<String> rooms =
            bridge.findAvailableRooms(
                date,
                LocalTime.of(22, 0),
                LocalTime.of(23, 0),
                4
            );

        assertTrue(rooms.isEmpty());
    }
        // Story 2 - Successful reservation
    @Test
    void reserveAvailableRoom() {
        assertTrue(
            bridge.reserveRoom("1-101", date, start, end, 4)
        );
    }

    // Story 2 - Overlapping reservation
    @Test
    void reserveOccupiedRoom() {
        assertFalse(
            bridge.reserveRoom("1-102", date, start, end, 4)
        );
    }

    // Story 2 - Exceeding room capacity
    @Test
    void reserveRoomAboveCapacity() {
        assertFalse(
            bridge.reserveRoom("1-101", date, start, end, 20)
        );
    }

    // Story 2 - Outside availability
    @Test
    void reserveOutsideAvailability() {
        assertFalse(
            bridge.reserveRoom(
                "1-101",
                date,
                LocalTime.of(22, 0),
                LocalTime.of(23, 0),
                4
            )
        );
    }
        // Story 3 - View reservations
    @Test
    void viewMyReservations() {
        assertTrue(
            bridge.getMyReservations().contains("R1")
        );
    }

    // Story 3 - Cancel own reservation
    @Test
    void cancelMyReservation() {
        assertTrue(bridge.cancelReservation("R1"));

        assertFalse(
            bridge.getMyReservations().contains("R1")
        );
    }

    // Story 3 - Cancel another student's reservation
    @Test
    void cancelOtherStudentReservation() {
        assertFalse(bridge.cancelReservation("R2"));
    }

    // Story 3 - Room available after cancellation
    @Test
    void roomAvailableAfterCancellation() {
        assertTrue(bridge.cancelReservation("R1"));

        assertTrue(
            bridge.findAvailableRooms(date, start, end, 4)
                  .contains("1-103")
        );
    }
        // Story 4 - Join waiting list
    @Test
    void joinWaitingListForOccupiedRoom() {
        assertTrue(
            bridge.joinWaitingList(
                "1-102", date, start, end
            )
        );
    }

    // Story 4 - Room is available
    @Test
    void joinWaitingListForAvailableRoom() {
        assertFalse(
            bridge.joinWaitingList(
                "1-101", date, start, end
            )
        );
    }

    // Story 4 - Duplicate waiting list request
    @Test
    void joinWaitingListTwice() {
        assertTrue(
            bridge.joinWaitingList(
                "1-102", date, start, end
            )
        );

        assertFalse(
            bridge.joinWaitingList(
                "1-102", date, start, end
            )
        );
    }
        // Story 5 - Add new room
    @Test
    void addNewRoom() {
        assertTrue(bridge.login("900000001", "admin@test.com"));
        assertTrue(bridge.addRoom("1", "105", 10));
    }

    // Story 5 - Duplicate room
    @Test
    void addExistingRoom() {
        assertTrue(bridge.login("900000001", "admin@test.com"));
        assertFalse(bridge.addRoom("1", "101", 10));
    }

    // Story 5 - Same room number in another building
    @Test
    void addRoomInDifferentBuilding() {
        assertTrue(bridge.login("900000001", "admin@test.com"));
        assertTrue(bridge.addRoom("2", "101", 10));
    }

    // Story 5 - Invalid capacity
    @Test
    void addRoomWithNegativeCapacity() {
        assertTrue(bridge.login("900000001", "admin@test.com"));
        assertFalse(bridge.addRoom("1", "105", -5));
    }

    // Story 5 - Student without permission
    @Test
    void studentCannotAddRoom() {
        assertTrue(bridge.login("900000002", "student@test.com"));
        assertFalse(bridge.addRoom("1", "105", 10));
    }
        // Story 6 - Set room availability
    @Test
    void setRoomAvailability() {
        assertTrue(bridge.login("900000001", "admin@test.com"));

        assertTrue(
            bridge.setAvailability("1-101", date, start, end)
        );
    }

    // Story 6 - Room does not exist
    @Test
    void setAvailabilityForUnknownRoom() {
        assertTrue(bridge.login("900000001", "admin@test.com"));

        assertFalse(
            bridge.setAvailability("9-999", date, start, end)
        );
    }

    // Story 6 - Invalid time range
    @Test
    void setInvalidAvailability() {
        assertTrue(bridge.login("900000001", "admin@test.com"));

        assertFalse(
            bridge.setAvailability("1-101", date, end, start)
        );
    }

    // Story 6 - Student without permission
    @Test
    void studentCannotSetAvailability() {
        assertTrue(bridge.login("900000002", "student@test.com"));

        assertFalse(
            bridge.setAvailability("1-101", date, start, end)
        );
    }

    // Story 6 - Find room after setting availability
    @Test
    void findRoomAfterSettingAvailability() {
        assertTrue(bridge.login("900000001", "admin@test.com"));
        assertTrue(bridge.addRoom("1", "106", 10));
        assertTrue(
            bridge.setAvailability("1-106", date, start, end)
        );

        assertTrue(bridge.login("900000002", "student@test.com"));

        assertTrue(
            bridge.findAvailableRooms(date, start, end, 4)
                  .contains("1-106")
        );
    }
        // Authentication - Valid user
    @Test
    void loginWithValidDetails() {
        assertTrue(
            bridge.login("900000002", "student@test.com")
        );
    }

    // Authentication - Wrong email
    @Test
    void loginWithWrongEmail() {
        assertFalse(
            bridge.login("900000002", "wrong@test.com")
        );
    }

    // Authentication - Unknown user
    @Test
    void loginWithUnknownId() {
        assertFalse(
            bridge.login("999999999", "student@test.com")
        );
    }

    // Authentication - Mismatched user details
    @Test
    void loginWithMismatchedDetails() {
        assertFalse(
            bridge.login("900000002", "admin@test.com")
        );
    }
        // Concurrent reservations
    @Test
    void preventConcurrentReservations() throws Exception {

        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        CountDownLatch startSignal = new CountDownLatch(1);

        try {
            Callable<Boolean> request = () -> {
                startSignal.await();

                return bridge.reserveRoom(
                    "1-101", date, start, end, 4
                );
            };

            Future<Boolean> first = executor.submit(request);
            Future<Boolean> second = executor.submit(request);

            startSignal.countDown();

            boolean result1 = first.get(5, TimeUnit.SECONDS);
            boolean result2 = second.get(5, TimeUnit.SECONDS);

            assertTrue(result1 ^ result2);

        } finally {
            executor.shutdownNow();
        }
    }
        // Failed reservation does not change reservations
    @Test
    void failedReservationDoesNotChangeData() {

        List<String> before =
            List.copyOf(bridge.getMyReservations());

        assertFalse(
            bridge.reserveRoom("1-102", date, start, end, 4)
        );

        List<String> after =
            bridge.getMyReservations();

        assertEquals(before, after);
    }

    // Failed reservation does not block an available room
    @Test
    void failedReservationDoesNotBlockRoom() {

        assertFalse(
            bridge.reserveRoom("1-101", date, start, end, 20)
        );

        assertTrue(
            bridge.findAvailableRooms(date, start, end, 4)
                  .contains("1-101")
        );
    }
}
