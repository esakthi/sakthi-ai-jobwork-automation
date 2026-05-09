package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "assets")
@Data
@EqualsAndHashCode(callSuper = true)
public class Asset extends BaseEntity {
    @Column(nullable = false)
    private String name;

    private String serialNumber;
    private String category;
    private LocalDate purchaseDate;
    private BigDecimal purchasePrice;
    private String status; // ACTIVE, DISPOSED, UNDER_REPAIR
}
