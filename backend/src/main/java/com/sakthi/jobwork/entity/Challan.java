package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@Entity
@Table(name = "challans")
@Data
@EqualsAndHashCode(callSuper = true)
public class Challan extends BaseEntity {
    private String challanNumber;
    private String customerChallanNumber;

    @Enumerated(EnumType.STRING)
    private ChallanType type; // INWARD, OUTWARD

    private LocalDateTime challanDate;

    @ManyToOne
    @JoinColumn(name = "partner_id")
    private BusinessPartner partner; // Client or Supplier

    private String status;
}

enum ChallanType {
    INWARD, OUTWARD
}
