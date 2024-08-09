package com.cengo.muzayedebackendv2.domain.response.auction;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuctionResponse(
        UUID id,
        String name,
        String description,
        LocalDateTime startTime,
        LocalDateTime endTime,
        AssetResponse coverAsset
) {
}
