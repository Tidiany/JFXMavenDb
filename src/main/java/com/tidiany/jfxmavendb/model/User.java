package com.tidiany.jfxmavendb.model;

public class User {
    private int id;
    private String username;
    private String passwordHash;
    private String role;

    public User() {
    }

    public User(int id, String username, String passwordHash, String role) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public int id() {
        return id;
    }

    public User setId(int id) {
        this.id = id;
        return this;
    }

    public String username() {
        return username;
    }

    public User setUsername(String username) {
        this.username = username;
        return this;
    }

    public String passwordHash() {
        return passwordHash;
    }

    public User setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
        return this;
    }

    public String role() {
        return role;
    }

    public User setRole(String role) {
        this.role = role;
        return this;
    }
}
