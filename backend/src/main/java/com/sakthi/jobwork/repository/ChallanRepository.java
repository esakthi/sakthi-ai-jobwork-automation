package com.sakthi.jobwork.repository;

import com.sakthi.jobwork.entity.Challan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChallanRepository extends JpaRepository<Challan, Long> {
    List<Challan> findByOrganizationId(Long organizationId);
}
