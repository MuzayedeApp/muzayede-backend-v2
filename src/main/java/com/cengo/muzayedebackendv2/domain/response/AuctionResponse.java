package com.cengo.muzayedebackendv2.domain.response;

import com.cengo.muzayedebackendv2.domain.entity.enums.AuctionState;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuctionResponse(
        UUID id,
        String name,
        String description,
        LocalDateTime startTime,
        LocalDateTime endTime,
        AuctionState state,
        AssetResponse coverAsset
) {
}
