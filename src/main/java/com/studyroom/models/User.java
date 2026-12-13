package com.studyroom.models;

public class User {

    private String firstName;
    private String lastName;
    private String id;
    private String email;
    private Role role;

    public User() {
    }

    public User(String firstName, String lastName,
                String id, String email, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }
}