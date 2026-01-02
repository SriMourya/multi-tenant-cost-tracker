package com.srimourya.costtracker.service;

import com.srimourya.costtracker.config.TenantContext;
import com.srimourya.costtracker.model.CostRecord;
import com.srimourya.costtracker.model.Team;
import com.srimourya.costtracker.repo.CostRecordRepository;
import com.srimourya.costtracker.repo.TeamRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class CostRecordService {private final CostRecordRepository costRecordRepository;
    private final TeamRepository teamRepository;

    public CostRecordService(CostRecordRepository costRecordRepository,
                             TeamRepository teamRepository) {
        this.costRecordRepository = costRecordRepository;
        this.teamRepository = teamRepository;
    }

    // Create daily cost record
    public CostRecord createCostRecord(
            @NotNull  UUID teamId,
            @NotNull LocalDate date,
            @NotNull @Positive BigDecimal costAmount) {

        UUID tenantId = TenantContext.getTenantId();

        // 1. Ensure team belongs to current tenant
        Team team = teamRepository
                .findByIdAndTenant_Id(teamId, tenantId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Team not found for tenant"
                ));

        // 2. Check duplicate (team + date)
        boolean exists = costRecordRepository
                .existsByTeam_IdAndDate(teamId, date);

        if (exists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cost record already exists for this team and date"
            );
        }

        // 3. Create cost record
        CostRecord record = new CostRecord();
        record.setTeam(team);
        record.setDate(date);
        record.setCostAmount(costAmount);

        return costRecordRepository.save(record);
    }

    // List cost records for tenant in date range
    public List<CostRecord> listCostRecords(LocalDate from, LocalDate to) {

        UUID tenantId = TenantContext.getTenantId();

        return costRecordRepository
                .findAllByTeam_Tenant_IdAndDateBetween(tenantId, from, to);
    }
    public BigDecimal getTotalCostForTeam(UUID teamId,
                                          LocalDate from,
                                          LocalDate to) {

        UUID tenantId = TenantContext.getTenantId();

        BigDecimal sum=costRecordRepository.sumCostForTeam(
                tenantId, teamId, from, to
        );
        return sum != null ? sum : BigDecimal.ZERO;
    }

}
