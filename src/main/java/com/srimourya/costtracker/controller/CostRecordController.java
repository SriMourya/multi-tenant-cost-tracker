package com.srimourya.costtracker.controller;

import com.srimourya.costtracker.dto.CreateCostRecordRequest;
import com.srimourya.costtracker.model.CostRecord;
import com.srimourya.costtracker.service.CostRecordService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cost-records")
public class CostRecordController {

    private final CostRecordService costRecordService;

    public CostRecordController(CostRecordService costRecordService) {
        this.costRecordService = costRecordService;
    }

    // POST /cost-records
    @PostMapping
    public ResponseEntity<CostRecord> createCostRecord(
            @Valid @RequestBody CreateCostRecordRequest request) {

        CostRecord created = costRecordService.createCostRecord(
                request.getTeamId(),
                request.getDate(),
                request.getCostAmount()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    // GET /cost-records?from=&to=
    @GetMapping()
    public ResponseEntity<List<CostRecord>> listCostRecords(
            @RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate  from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        return ResponseEntity.ok(
                costRecordService.listCostRecords(from, to)
        );
    }
    @GetMapping("/totalteam")
    public ResponseEntity<BigDecimal> getTotalCostForTeam(
            @RequestParam UUID teamId,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to) {

        return ResponseEntity.ok(
                costRecordService.getTotalCostForTeam(teamId, from, to)
        );
    }
}