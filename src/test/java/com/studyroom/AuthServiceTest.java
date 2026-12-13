package com.studyroom;

import com.studyroom.models.User;
import com.studyroom.models.Role;
import com.studyroom.services.AuthService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    private AuthService authService;
    private User student;
    private User admin;

    @BeforeEach
    void setUp() {
        student = new User(
            "Noa", "Student", "100000001",
            "student@example.com", Role.STUDENT
        );

        admin = new User(
            "Dana", "Admin", "100000003",
            "admin@example.com", Role.ADMIN
        );

        authService = new AuthService(
            List.of(student, admin)
        );
    }

    @Test
    void testLoginSuccess() {
        User result = authService.login(
            "100000001", "student@example.com"
        );

        assertEquals(student, result);
    }

    @Test
    void testLoginInvalidId() {
        assertNull(authService.login(
            "999999999", "student@example.com"
        ));
    }

    @Test
    void testLoginInvalidEmail() {
        assertNull(authService.login(
            "100000001", "wrong@example.com"
        ));
    }

    @Test
    void testAdminPermission() {
        assertTrue(authService.isAdmin(admin));
        assertFalse(authService.isAdmin(student));
    }

    @Test
    void testStudentPermission() {
        assertTrue(authService.isStudent(student));
        assertFalse(authService.isStudent(admin));
    }

    @Test
    void testNullCredentials() {
        assertNull(authService.login(null, null));
    }
}