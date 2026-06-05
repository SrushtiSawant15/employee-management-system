package com.company.hrms.controller;

import com.company.hrms.dto.DashboardStats;
import com.company.hrms.service.DashboardService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<DashboardStats> getDashboard() {

        return ResponseEntity.ok(
                dashboardService.getDashboardStats());
    }
}