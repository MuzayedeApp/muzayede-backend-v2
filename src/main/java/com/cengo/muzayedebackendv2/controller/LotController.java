package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.LotSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.LotResponse;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.service.LotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lots")
@RequiredArgsConstructor
public class LotController {
    private final LotService lotService;

    @AdminRole
    @PostMapping
    public ResponseEntity<LotResponse> save(@RequestPart @Valid LotSaveRequest lotSaveRequest,
                                            @RequestPart MultipartFile coverImage,
                                            @RequestPart List<MultipartFile> assets) {
        return ResponseEntity.ok(lotService.saveLot(lotSaveRequest, coverImage, assets));
    }
}
