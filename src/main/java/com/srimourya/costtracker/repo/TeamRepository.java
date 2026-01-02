package com.srimourya.costtracker.repo;

import com.srimourya.costtracker.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TeamRepository extends JpaRepository<Team, UUID> {
    Optional<Team> findByIdAndTenant_Id(UUID teamId, UUID tenantId);
    List<Team> findAllByTenant_Id(UUID tenantId);
}
