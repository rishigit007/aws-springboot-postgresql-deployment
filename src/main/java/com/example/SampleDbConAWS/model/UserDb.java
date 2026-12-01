package com.example.SampleDbConAWS.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usersdb")
public class UserDb {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Lets PostgreSQL auto-increment the ID
    private Long id;

    private String name;
    private String city;

    // Default Constructor (Required by JPA)
    public UserDb() {}

    // Parameterized Constructor (You don't need to pass 'id' here, DB handles it)
    public UserDb(String name, String city) {
        this.name = name;
        this.city = city;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }



}
