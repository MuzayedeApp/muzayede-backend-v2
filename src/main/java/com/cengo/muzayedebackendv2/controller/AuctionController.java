package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.response.auction.AuctionResponse;
import com.cengo.muzayedebackendv2.security.permission.PermitAll;
import com.cengo.muzayedebackendv2.service.AuctionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @PermitAll
    @GetMapping("/current")
    public ResponseEntity<AuctionResponse> getCurrentAuction() {
        return ResponseEntity.ok(auctionService.getCurrentAuction());
    }

    @PermitAll
    @GetMapping("/pasts")
    public ResponseEntity<Page<AuctionResponse>> getPastAuctions(Pageable pageable) {
        return ResponseEntity.ok(auctionService.getPastAuctions(pageable));
    }

}
