package com.sakthi.jobwork.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "business_partners")
@Data
@EqualsAndHashCode(callSuper = true)
public class BusinessPartner extends BaseEntity {
    private String name;
    private String type; // CLIENT, SUPPLIER, VENDOR
    private String gstNumber;
    private String email;
    private String phone;
    private String address;
}
