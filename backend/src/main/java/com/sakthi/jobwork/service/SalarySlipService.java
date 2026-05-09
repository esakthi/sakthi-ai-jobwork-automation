package com.sakthi.jobwork.service;

import com.sakthi.jobwork.entity.SalarySlip;
import com.sakthi.jobwork.repository.SalarySlipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalarySlipService {
    private final SalarySlipRepository salarySlipRepository;

    public List<SalarySlip> getAllSalarySlips(Long organizationId) {
        return salarySlipRepository.findByOrganizationId(organizationId);
    }

    public SalarySlip createSalarySlip(SalarySlip salarySlip) {
        return salarySlipRepository.save(salarySlip);
    }
}
