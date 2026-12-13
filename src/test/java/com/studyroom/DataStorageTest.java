package com.studyroom;

import com.studyroom.models.User;
import com.studyroom.models.Role;
import com.studyroom.storage.DataStorage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class DataStorageTest {

    @TempDir
    Path tempDir;

    private final DataStorage storage = new DataStorage();

    @Test
    void testLoadUsers() throws IOException {
        List<User> users = storage.load(
            "data/users.json", User.class
        );

        assertEquals(3, users.size());
        assertEquals("100000001", users.get(0).getId());
        assertEquals(Role.STUDENT, users.get(0).getRole());
    }

    @Test
    void testSaveUsers() throws IOException {
        String filePath = tempDir.resolve("users.json").toString();

        User user = new User(
            "Test", "Student", "100000004",
            "test@example.com", Role.STUDENT
        );

        storage.save(filePath, List.of(user));

        List<User> loadedUsers = storage.load(
            filePath, User.class
        );

        assertEquals(1, loadedUsers.size());
        assertEquals(user.getId(), loadedUsers.get(0).getId());
        assertEquals(user.getEmail(), loadedUsers.get(0).getEmail());
        assertEquals(user.getRole(), loadedUsers.get(0).getRole());
    }

    @Test
    void testLoadMissingFile() throws IOException {
        String filePath = tempDir.resolve("missing.json").toString();

        List<User> users = storage.load(
            filePath, User.class
        );

        assertTrue(users.isEmpty());
    }
}