package com.srimourya.costtracker.repo;

import com.srimourya.costtracker.model.CostRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface CostRecordRepository extends JpaRepository<CostRecord, UUID>{
    List<CostRecord> findAllByTeam_Tenant_IdAndDateBetween(
            UUID tenantId,
            LocalDate from,
            LocalDate to
    );

    boolean existsByTeam_IdAndDate(UUID teamId, LocalDate date);
    @Query("""
        SELECT t.id, t.name, SUM(c.costAmount)
        FROM CostRecord c
        JOIN c.team t
        WHERE t.tenant.id = :tenantId
          AND c.date BETWEEN :from AND :to
        GROUP BY t.id, t.name
    """)
    List<Object[]> sumCostGroupedByTeam(
            @Param("tenantId") UUID tenantId,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to
    );

    @Query("""
    SELECT SUM(c.costAmount)
    FROM CostRecord c
    WHERE c.team.id = :teamId
      AND c.team.tenant.id = :tenantId
      AND c.date BETWEEN :from AND :to
""")
    BigDecimal sumCostForTeam(
            @Param("tenantId") UUID tenantId,
            @Param("teamId") UUID teamId,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to
    );

}