package com.sakthi.jobwork.repository;

import com.sakthi.jobwork.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByOrganizationId(Long organizationId);
}
