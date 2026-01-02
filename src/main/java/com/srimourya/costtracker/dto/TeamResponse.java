package com.srimourya.costtracker.dto;

import com.srimourya.costtracker.model.Tenant;

import java.util.UUID;

public class TeamResponse {
    private UUID id;
    private UUID tenantId;
    private String name;

    public TeamResponse(UUID id,UUID tenantid, String name) {
        this.id=id;
        this.tenantId = tenantId;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    public String getName() {
        return name;
    }
}
