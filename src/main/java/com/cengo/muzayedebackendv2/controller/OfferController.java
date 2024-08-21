package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.OfferRequest;
import com.cengo.muzayedebackendv2.domain.response.OfferResponse;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import com.cengo.muzayedebackendv2.security.permission.UserRole;
import com.cengo.muzayedebackendv2.service.OfferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@UserRole
@RestController
@RequestMapping("/api/v1/bids")
@RequiredArgsConstructor
public class OfferController {
    private final OfferService offerService;

    @PostMapping
    public ResponseEntity<OfferResponse> save(@AuthenticationPrincipal UserPrincipal user,
                                              @RequestBody @Valid OfferRequest offerRequest) {
        return ResponseEntity.ok(offerService.saveOffer(offerRequest, user.getUserId()));
    }
}
