package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.validation.IsDeletable;
import com.cengo.muzayedebackendv2.domain.validation.IsUpdatable;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@AdminRole
@RestController
@RequestMapping("/api/v1/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;

    @PutMapping("/{assetId}")
    public ResponseEntity<AssetResponse> update(@PathVariable @IsUpdatable(IsUpdatable.EntityType.ASSET) UUID assetId,
                                                @RequestPart MultipartFile file) {
        return ResponseEntity.ok(assetService.updateAsset(assetId, file));
    }

    @DeleteMapping("/{assetId}")
    public ResponseEntity<Object> delete(@PathVariable
                                         @IsUpdatable(IsUpdatable.EntityType.ASSET)
                                         @IsDeletable
                                         UUID assetId) {
        assetService.deleteAsset(assetId);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id1}/{id2}")
    public ResponseEntity<List<AssetResponse>> changeOrder(@PathVariable @IsUpdatable(IsUpdatable.EntityType.ASSET) UUID id1,
                                                           @PathVariable @IsUpdatable(IsUpdatable.EntityType.ASSET) UUID id2) {
        return ResponseEntity.ok(assetService.changeOrder(id1, id2));
    }
}
