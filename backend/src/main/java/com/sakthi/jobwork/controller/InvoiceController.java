package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.entity.Invoice;
import com.sakthi.jobwork.service.InvoiceService;
import com.sakthi.jobwork.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService invoiceService;

    @GetMapping
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        return ResponseEntity.ok(invoiceService.getAllInvoices(SecurityUtils.getCurrentOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody Invoice invoice) {
        invoice.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(invoiceService.createInvoice(invoice));
    }
}
