package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.entity.SalarySlip;
import com.sakthi.jobwork.service.SalarySlipService;
import com.sakthi.jobwork.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/salary-slips")
@RequiredArgsConstructor
public class SalarySlipController {
    private final SalarySlipService salarySlipService;

    @GetMapping
    public ResponseEntity<List<SalarySlip>> getAllSalarySlips() {
        return ResponseEntity.ok(salarySlipService.getAllSalarySlips(SecurityUtils.getCurrentOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<SalarySlip> createSalarySlip(@RequestBody SalarySlip salarySlip) {
        salarySlip.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(salarySlipService.createSalarySlip(salarySlip));
    }
}
