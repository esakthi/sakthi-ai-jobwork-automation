package com.sakthi.jobwork.controller;

import com.sakthi.jobwork.entity.Asset;
import com.sakthi.jobwork.service.AssetService;
import com.sakthi.jobwork.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/assets")
@RequiredArgsConstructor
public class AssetController {
    private final AssetService assetService;

    @GetMapping
    public ResponseEntity<List<Asset>> getAllAssets() {
        return ResponseEntity.ok(assetService.getAllAssets(SecurityUtils.getCurrentOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<Asset> createAsset(@RequestBody Asset asset) {
        asset.setOrganizationId(SecurityUtils.getCurrentOrganizationId());
        return ResponseEntity.ok(assetService.createAsset(asset));
    }
}
