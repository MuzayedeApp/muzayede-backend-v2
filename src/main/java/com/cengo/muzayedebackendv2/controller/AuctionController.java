package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.AuctionSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.AuctionUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AuctionDetailResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionDraftResponse;
import com.cengo.muzayedebackendv2.domain.response.AuctionResponse;
import com.cengo.muzayedebackendv2.domain.validation.IsDraftable;
import com.cengo.muzayedebackendv2.domain.validation.IsUpdatable;
import com.cengo.muzayedebackendv2.security.permission.AdminRole;
import com.cengo.muzayedebackendv2.security.permission.PermitAll;
import com.cengo.muzayedebackendv2.service.AuctionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @AdminRole
    @PostMapping
    public ResponseEntity<AuctionResponse> save(@RequestPart @Valid AuctionSaveRequest auctionSaveRequest,
                                                @RequestPart(required = false) MultipartFile image) {
        return ResponseEntity.ok(auctionService.saveAuction(auctionSaveRequest, image));
    }

    @AdminRole
    @PutMapping("/{auctionId}")
    public ResponseEntity<AuctionResponse> update(@PathVariable @IsUpdatable(IsUpdatable.EntityType.AUCTION) UUID auctionId,
                                                  @RequestBody @Valid AuctionUpdateRequest auctionUpdateRequest) {
        return ResponseEntity.ok(auctionService.updateAuction(auctionId, auctionUpdateRequest));
    }

    @AdminRole
    @DeleteMapping("/{auctionId}")
    public ResponseEntity<Object> delete(@PathVariable @IsUpdatable(IsUpdatable.EntityType.AUCTION) UUID auctionId) {
        auctionService.deleteAuction(auctionId);
        return ResponseEntity.ok().build();
    }

    @AdminRole
    @PatchMapping("/{auctionId}/set-ready")
    public ResponseEntity<AuctionResponse> setReady(@PathVariable @IsUpdatable(IsUpdatable.EntityType.AUCTION) UUID auctionId) {
        return ResponseEntity.ok(auctionService.setReady(auctionId));
    }

    @AdminRole
    @PatchMapping("/{auctionId}/set-draft")
    public ResponseEntity<AuctionResponse> setDraft(@PathVariable @IsDraftable UUID auctionId) {
        return ResponseEntity.ok(auctionService.setDraft(auctionId));
    }

    @AdminRole
    @GetMapping("/{auctionId}")
    public ResponseEntity<AuctionResponse> getAuction(@PathVariable UUID auctionId) {
        return ResponseEntity.ok(auctionService.getAuctionById(auctionId));
    }

    @AdminRole
    @GetMapping("/drafts")
    public ResponseEntity<List<AuctionDraftResponse>> getDraftAuctions() {
        return ResponseEntity.ok(auctionService.getDraftAuctions());
    }

    @PermitAll
    @GetMapping("/current")
    public ResponseEntity<AuctionDetailResponse> getCurrentAuction() {
        return ResponseEntity.ok(auctionService.getCurrentAuction());
    }

    @PermitAll
    @GetMapping("/pasts")
    public ResponseEntity<Page<AuctionDetailResponse>> getPastAuctions(Pageable pageable) {
        return ResponseEntity.ok(auctionService.getPastAuctions(pageable));
    }

}
