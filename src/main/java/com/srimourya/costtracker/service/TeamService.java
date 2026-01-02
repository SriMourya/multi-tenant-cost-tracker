package com.srimourya.costtracker.service;

import com.srimourya.costtracker.config.TenantContext;
import com.srimourya.costtracker.model.Team;

import com.srimourya.costtracker.model.Tenant;
import com.srimourya.costtracker.repo.TeamRepository;
import com.srimourya.costtracker.repo.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TeamService {

    private final TenantRepository tenantRepository;
    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository,TenantRepository tenantRepository){
        this.teamRepository=teamRepository;
        this.tenantRepository=tenantRepository;
    }

    public Team createTeam(String name) {
        UUID tenantId = TenantContext.getTenantId();

        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        Team team = new Team();
        team.setName(name);
        team.setTenant(tenant);

        // 4. Save and return
        return teamRepository.save(team);



    }
    // List all teams for current tenant
    public List<Team> listTeams() {

        UUID tenantId = TenantContext.getTenantId();

        return teamRepository.findAllByTenant_Id(tenantId);
    }
}
