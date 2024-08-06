package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.response.AuctionResponse;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.service.AuctionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @AdminRole
    @PostMapping
    public ResponseEntity<AuctionResponse> save(@RequestPart @Valid AuctionSaveRequest auctionSaveRequest,
                                                @RequestPart MultipartFile image) {
        return ResponseEntity.ok(auctionService.saveAuction(auctionSaveRequest, image));
    }
}
