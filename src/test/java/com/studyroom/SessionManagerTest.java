package com.studyroom;

import com.studyroom.models.User;
import com.studyroom.models.Role;
import com.studyroom.services.SessionManager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionManagerTest {

    private final SessionManager sessionManager =
            new SessionManager();

    private final User user = new User(
            "Noa", "Student", "100000001",
            "student@example.com", Role.STUDENT);

    @Test
    void testCreateSession() {
        String token = sessionManager.createSession(user);
        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void testGetUserByToken() {
        String token = sessionManager.createSession(user);
        assertEquals(user, sessionManager.getUser(token));
    }

    @Test
    void testInvalidToken() {
        assertNull(sessionManager.getUser("wrong-token"));
    }

    @Test
    void testNullToken() {
        assertNull(sessionManager.getUser(null));
    }

    @Test
    void testUniqueTokens() {
        String token1 = sessionManager.createSession(user);
        String token2 = sessionManager.createSession(user);

        assertNotEquals(token1, token2);
    }

    @Test
    void testLogout() {
        String token = sessionManager.createSession(user);

        sessionManager.logout(token);

        assertNull(sessionManager.getUser(token));
    }
}