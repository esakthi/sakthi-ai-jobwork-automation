package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "salary_slips")
@Data
@EqualsAndHashCode(callSuper = true)
public class SalarySlip extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private Integer month;
    private Integer year;
    private BigDecimal basicPay;
    private BigDecimal allowance;
    private BigDecimal deductions;
    private BigDecimal netSalary;
    private LocalDate paymentDate;
    private String status; // PAID, PENDING
}
