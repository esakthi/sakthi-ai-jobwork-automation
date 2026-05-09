package com.sakthi.jobwork.service;

import com.sakthi.jobwork.entity.Asset;
import com.sakthi.jobwork.repository.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {
    private final AssetRepository assetRepository;

    public List<Asset> getAllAssets(Long organizationId) {
        return assetRepository.findByOrganizationId(organizationId);
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }
}
