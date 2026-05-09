package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.dto.CreateProductRequest;
import com.sakthi.jobwork.entity.Product;
import com.sakthi.jobwork.service.ProductService;
import com.sakthi.jobwork.security.SecurityUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        Long organizationId = SecurityUtils.getCurrentOrganizationId();
        return ResponseEntity.ok(productService.getAllProducts(organizationId));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setAttributes(request.getAttributes());
        product.setUnitPrice(request.getUnitPrice());
        product.setUnitType(request.getUnitType());
        product.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(productService.createProduct(product));
    }
}
