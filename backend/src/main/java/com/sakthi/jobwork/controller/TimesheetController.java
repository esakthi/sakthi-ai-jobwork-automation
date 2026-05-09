package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.entity.Timesheet;
import com.sakthi.jobwork.service.TimesheetService;
import com.sakthi.jobwork.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/timesheets")
@RequiredArgsConstructor
public class TimesheetController {
    private final TimesheetService timesheetService;

    @GetMapping
    public ResponseEntity<List<Timesheet>> getAllTimesheets() {
        return ResponseEntity.ok(timesheetService.getAllTimesheets(SecurityUtils.getCurrentOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<Timesheet> createTimesheet(@RequestBody Timesheet timesheet) {
        timesheet.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(timesheetService.saveTimesheet(timesheet));
    }
}
