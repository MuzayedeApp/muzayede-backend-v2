package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.LotSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.LotUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.LotResponse;
import com.cengo.muzayedebackendv2.domain.validation.IsUpdatable;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.security.permission.UserRole;
import com.cengo.muzayedebackendv2.service.LotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lots")
@RequiredArgsConstructor
public class LotController {
    private final LotService lotService;

    @AdminRole
    @PostMapping
    public ResponseEntity<LotResponse> save(@RequestPart @Valid LotSaveRequest lotSaveRequest,
                                            @RequestPart(required = false) MultipartFile coverImage,
                                            @RequestPart(required = false) List<MultipartFile> assets) {
        return ResponseEntity.ok(lotService.saveLot(lotSaveRequest, coverImage, assets));
    }

    @AdminRole
    @PutMapping("/{lotId}")
    public ResponseEntity<LotResponse> update(@PathVariable @IsUpdatable(IsUpdatable.EntityType.LOT) UUID lotId,
                                              @RequestBody @Valid LotUpdateRequest lotUpdateRequest) {
        return ResponseEntity.ok(lotService.updateLot(lotId, lotUpdateRequest));
    }

    @AdminRole
    @DeleteMapping("/{lotId}")
    public ResponseEntity<LotResponse> delete(@PathVariable @IsUpdatable(IsUpdatable.EntityType.LOT) UUID lotId) {
        lotService.deleteLot(lotId);
        return ResponseEntity.ok().build();
    }

    @UserRole
    @GetMapping("/{lotId}")
    public ResponseEntity<LotResponse> getLot(@PathVariable UUID lotId) {
        return ResponseEntity.ok(lotService.getLotById(lotId));
    }
}
