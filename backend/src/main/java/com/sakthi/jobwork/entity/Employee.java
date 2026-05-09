package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Data
@EqualsAndHashCode(callSuper = true)
public class Employee extends BaseEntity {
    private String firstName;
    private String lastName;
    private String employeeCode;
    private String designation;
    private LocalDate joiningDate;
    private java.math.BigDecimal basicSalary;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
