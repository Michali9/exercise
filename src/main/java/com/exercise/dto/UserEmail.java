package com.exercise.dto;

public class UserEmail {

    private String firstName;
    private String email;

    public UserEmail(String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    // Getters & Setters

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
