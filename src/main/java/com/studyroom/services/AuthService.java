package com.studyroom.services;

import com.studyroom.models.User;
import com.studyroom.models.Role;
import java.util.List;

public class AuthService {

    private final List<User> users;

    public AuthService(List<User> users) {
        this.users = users;
    }

    public User login(String id, String email) {
        if (id == null || email == null) {
            return null;
        }

        for (User user : users) {
            if (id.equals(user.getId()) &&
                email.equalsIgnoreCase(user.getEmail())) {
                return user;
            }
        }

        return null;
    }

    public boolean isAdmin(User user) {
        return user != null &&
               user.getRole() == Role.ADMIN;
    }

    public boolean isStudent(User user) {
        return user != null &&
               user.getRole() == Role.STUDENT;
    }
}