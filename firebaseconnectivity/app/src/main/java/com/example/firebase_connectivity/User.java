package com.example.firebase_connectivity; // Make sure this matches your package name!

public class User {
    public String name;
    public String status;

    // Firebase REQUIRES an empty constructor to work properly. Do not delete this!
    public User() {
    }

    public User(String name, String status) {
        this.name = name;
        this.status = status;
    }
}