package com.sakthi.jobwork.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private String category;
    private Map<String, Object> attributes;
    private BigDecimal unitPrice;
    private String unitType;
}
