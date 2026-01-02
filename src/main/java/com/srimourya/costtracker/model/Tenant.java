package com.srimourya.costtracker.model;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Tenant {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(unique = true,nullable = false)
    private String name;

    public Tenant() {

    }

    public Tenant(String name) {
        this.name = name;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
