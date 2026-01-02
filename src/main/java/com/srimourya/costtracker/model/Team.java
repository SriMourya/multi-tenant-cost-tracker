package com.srimourya.costtracker.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"tenant_id", "name"}
        )
)

public class Team {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name="tenant_id",nullable = false)
    private Tenant tenant;

    @Column(nullable = false)
    private String name;


    public Team() {
    }

    public Team(Tenant tenant, String name) {
        this.tenant = tenant;
        this.name = name;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
