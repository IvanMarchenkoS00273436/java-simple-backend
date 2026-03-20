package com.example.simplebackendspring;

public class User {
    public int Id;
    public String name;
    public String email;
    public String password;

    public User (int id, String name, String email) {
        Id = id;
        this.name = name;
        this.email = email;
    }
}
