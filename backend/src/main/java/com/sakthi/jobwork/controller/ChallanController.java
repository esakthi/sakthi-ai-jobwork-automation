package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.entity.Challan;
import com.sakthi.jobwork.service.ChallanService;
import com.sakthi.jobwork.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/challans")
@RequiredArgsConstructor
public class ChallanController {
    private final ChallanService challanService;

    @GetMapping
    public ResponseEntity<List<Challan>> getAllChallans() {
        return ResponseEntity.ok(challanService.getAllChallans(SecurityUtils.getCurrentOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<Challan> createChallan(@RequestBody Challan challan) {
        challan.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(challanService.createChallan(challan));
    }
}
