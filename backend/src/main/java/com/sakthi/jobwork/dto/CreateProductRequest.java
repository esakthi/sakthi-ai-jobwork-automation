package com.sakthi.jobwork.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class CreateProductRequest {
    @NotBlank(message = "Product name is required")
    private String name;

    private String category;
    private Map<String, Object> attributes;

    @NotNull(message = "Unit price is required")
    @Positive(message = "Unit price must be positive")
    private BigDecimal unitPrice;

    private String unitType;
}
