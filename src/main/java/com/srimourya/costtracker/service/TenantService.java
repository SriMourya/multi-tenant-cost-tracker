package com.srimourya.costtracker.service;


import com.srimourya.costtracker.model.Tenant;
import com.srimourya.costtracker.repo.TenantRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;


@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository){
        this.tenantRepository=tenantRepository;
    }

    public Tenant createTenant(String name){
        Tenant tenant = new Tenant();
        tenant.setName(name);


        return tenantRepository.save(tenant);
    }
}
