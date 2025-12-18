package com.example.graphqlpoc.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // ✅ IMPORTANT FIX
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;

    public User() {}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // getters & setters
}
