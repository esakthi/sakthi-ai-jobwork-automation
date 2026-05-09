package com.sakthi.jobwork.service;

import com.sakthi.jobwork.entity.Timesheet;
import com.sakthi.jobwork.repository.TimesheetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TimesheetService {
    private final TimesheetRepository timesheetRepository;

    public List<Timesheet> getAllTimesheets(Long organizationId) {
        return timesheetRepository.findByOrganizationId(organizationId);
    }

    public List<Timesheet> getEmployeeTimesheets(Long employeeId) {
        return timesheetRepository.findByEmployeeId(employeeId);
    }

    public Timesheet saveTimesheet(Timesheet timesheet) {
        return timesheetRepository.save(timesheet);
    }
}
