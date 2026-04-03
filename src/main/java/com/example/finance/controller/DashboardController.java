package com.example.finance.controller;

import com.example.finance.dto.DashboardSummaryDTO;
import com.example.finance.dto.MonthlyTrendDTO;
import com.example.finance.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Dashboard summary and financial trend APIs")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    @Operation(summary = "Get aggregated dashboard summary")
    public ResponseEntity<DashboardSummaryDTO> getSummary() {
        return ResponseEntity.ok(dashboardService.getDashboardSummary());
    }

    @GetMapping("/trends")
    @Operation(summary = "Get monthly income vs expense trends")
    public ResponseEntity<List<MonthlyTrendDTO>> getTrends() {
        return ResponseEntity.ok(dashboardService.getMonthlyTrends());
    }
}
