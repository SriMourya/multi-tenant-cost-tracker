package com.srimourya.costtracker.controller;

import com.srimourya.costtracker.model.Tenant;
import com.srimourya.costtracker.service.TenantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tenants")
public class TenantController {
    private final TenantService tenantService;

    public TenantController(TenantService tenantService){
        this.tenantService=tenantService;
    }

    @PostMapping
    public ResponseEntity<Tenant> createTenant(@RequestBody Tenant tenant){
        Tenant created=tenantService.createTenant(tenant.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(created);

    }






}
