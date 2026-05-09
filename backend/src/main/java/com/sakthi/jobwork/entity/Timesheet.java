package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDate;

@Entity
@Table(name = "timesheets")
@Data
@EqualsAndHashCode(callSuper = true)
public class Timesheet extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private LocalDate date;
    private Double hoursWorked;
    private Double overtimeHours;
    private String status; // SUBMITTED, APPROVED
}
