package com.sakthi.jobwork.repository;

import com.sakthi.jobwork.entity.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {
    List<Timesheet> findByOrganizationId(Long organizationId);
    List<Timesheet> findByEmployeeId(Long employeeId);
}
