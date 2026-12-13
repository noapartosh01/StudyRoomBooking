
package com.studyroom;
import com.studyroom.models.User;
import com.studyroom.models.Role;
import com.studyroom.services.AuthService;
import com.studyroom.services.RoomService;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.studyroom.models.Room;
import com.studyroom.storage.DataStorage;

public class RoomStorageTest {

    @TempDir
    Path tempDir;

    private final DataStorage storage = new DataStorage();

    @Test
    public void testSaveAndLoadRooms() throws IOException {

        String filePath =
            tempDir.resolve("rooms.json").toString();

        Room room = new Room("1", "101", 20);

        storage.save(filePath, List.of(room));

        List<Room> loadedRooms =
            storage.load(filePath, Room.class);

        assertEquals(1, loadedRooms.size());

        assertEquals("1",
            loadedRooms.get(0).getBuilding());

        assertEquals("101",
            loadedRooms.get(0).getRoomNumber());

        assertEquals(20,
            loadedRooms.get(0).getCapacity());
    }

    @Test
    public void testLoadMissingRoomsFile() throws IOException {

        String filePath =
            tempDir.resolve("rooms.json").toString();

        List<Room> rooms =
            storage.load(filePath, Room.class);

        assertTrue(rooms.isEmpty());
    }
    @Test
public void testAddedRoomIsSaved() throws IOException {

    String filePath =
        tempDir.resolve("rooms.json").toString();

    User admin = new User(
        "Noa", "Cohen", "123",
        "admin@test.com", Role.ADMIN
    );

    AuthService authService =
        new AuthService(List.of(admin));

    List<Room> rooms = new ArrayList<>();

    RoomService service =
        new RoomService(rooms, authService,
                        storage, filePath);

    Room room = new Room("1", "101", 20);

    assertTrue(service.addRoom(admin, room));

    List<Room> loadedRooms =
        storage.load(filePath, Room.class);

    assertEquals(1, loadedRooms.size());
    assertEquals("1", loadedRooms.get(0).getBuilding());
    assertEquals("101", loadedRooms.get(0).getRoomNumber());
    assertEquals(20, loadedRooms.get(0).getCapacity());
}
}