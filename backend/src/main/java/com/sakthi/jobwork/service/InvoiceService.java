package com.sakthi.jobwork.service;

import com.sakthi.jobwork.entity.Invoice;
import com.sakthi.jobwork.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;

    public List<Invoice> getAllInvoices(Long organizationId) {
        return invoiceRepository.findByOrganizationId(organizationId);
    }

    public Invoice createInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
}
