package com.srimourya.costtracker.service;

import com.srimourya.costtracker.config.TenantContext;
import com.srimourya.costtracker.model.CostRecord;
import com.srimourya.costtracker.repo.CostRecordRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ReportService {
    private final CostRecordRepository costRecordRepository;

    public ReportService(CostRecordRepository costRecordRepository) {
        this.costRecordRepository = costRecordRepository;
    }

    // Total cost for tenant
    public BigDecimal getTotalCost(LocalDate from, LocalDate to) {

        UUID tenantId = TenantContext.getTenantId();

        return costRecordRepository
                .findAllByTeam_Tenant_IdAndDateBetween(tenantId, from, to)
                .stream()
                .map(CostRecord::getCostAmount)   // BigDecimal
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Cost grouped by team
    public List<Object[]> getCostByTeam(LocalDate from, LocalDate to) {

        UUID tenantId = TenantContext.getTenantId();

        return costRecordRepository
                .sumCostGroupedByTeam(tenantId, from, to);
    }
}

