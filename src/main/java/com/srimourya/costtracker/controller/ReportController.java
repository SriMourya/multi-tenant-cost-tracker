package com.srimourya.costtracker.controller;


import com.srimourya.costtracker.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

private final ReportService reportService;

public ReportController(ReportService reportService) {
    this.reportService = reportService;
}


@GetMapping("/total")
public ResponseEntity<BigDecimal> getTotalCost(
        @RequestParam LocalDate from,
        @RequestParam LocalDate to) {

    return ResponseEntity.ok(
            reportService.getTotalCost(from, to)
    );
}

@GetMapping("/by-team")
public ResponseEntity<List<Object[]>> getCostByTeam(
        @RequestParam LocalDate from,
        @RequestParam LocalDate to) {

    return ResponseEntity.ok(
            reportService.getCostByTeam(from, to)
    );
}
}