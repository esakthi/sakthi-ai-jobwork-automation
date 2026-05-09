package com.sakthi.jobwork.repository;

import com.sakthi.jobwork.entity.SalarySlip;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalarySlipRepository extends JpaRepository<SalarySlip, Long> {
    List<SalarySlip> findByOrganizationId(Long organizationId);
}
